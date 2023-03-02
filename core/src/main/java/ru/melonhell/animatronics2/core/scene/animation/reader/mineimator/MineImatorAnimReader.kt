package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.scene.animation.Pose
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.Ease
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.Keyframe
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.RawKeyframe
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.MiProject
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.useful_shit.miproject.timeline.TimelineKeyframe
import ru.melonhell.animatronics2.core.utils.MathUtils
import java.io.File
import java.util.stream.Collectors

class MineImatorAnimReader(
    file: File,
    private val charId: String,
    private val frames: Int,
    override val isCycle: Boolean
) : AnimationReader {
    private val miProject: MiProject

    private val tempo: Int

    init {
        val mapper = JsonMapper.builder().configure(
            DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false
        ).build().apply {
            registerKotlinModule()
        }
        miProject = mapper.readValue(file, MiProject::class.java)
        tempo = miProject.project!!.tempo
    }

    override val duration: Int
        get() = frames * 1000 / tempo

    override fun getPoseAt(millis: Int): Pose {
        val timelines = miProject.timelines
        val pose = Pose()
        val i = millis * tempo / 1000.0
        for (timeline in timelines!!) {
            val keyframe = getKeyframe(i, timeline.keyframes!!) ?: continue
            if (timeline.id == charId) {
                pose["char"] = PosRot(keyframe.pos, keyframe.rot)
            }
            if (timeline.type == "bodypart" && timeline.partOf == charId) {
                when (timeline.modelPartName) {
                    "head" -> {
                        pose["head"] = PosRot(keyframe.pos, keyframe.rot)
                    }

                    "body" -> {
                        pose["bodyBottom"] = PosRot(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["bodyTop"] = PosRot(Vector3D.ZERO, bendRot)
                    }

                    "left_leg" -> {
                        pose["leftLegTop"] = PosRot(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["leftLegBottom"] = PosRot(Vector3D.ZERO, bendRot)
                    }

                    "right_leg" -> {
                        pose["rightLegTop"] = PosRot(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["rightLegBottom"] = PosRot(Vector3D.ZERO, bendRot)
                    }

                    "left_arm" -> {
                        pose["leftArmTop"] = PosRot(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(-1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["leftArmBottom"] = PosRot(Vector3D.ZERO, bendRot)
                    }

                    "right_arm" -> {
                        pose["rightArmTop"] = PosRot(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(-1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["rightArmBottom"] = PosRot(Vector3D.ZERO, bendRot)
                    }
                }
            }
        }
        return pose
    }

    private fun getKeyframe(frame: Double, timelineKeyframes: Map<String, TimelineKeyframe>): Keyframe? {
        val keys = timelineKeyframes.keys.stream().map { s: String? -> s!!.toInt() }.collect(Collectors.toList())
        if (keys.size == 0) return null
        keys.sort()
        var keyframe: RawKeyframe? = null
        if (frame == 0.0 || keys.size == 1) // Если кадр первый или единственный
            keyframe = getRawKeyframe(
                timelineKeyframes,
                keys[0]
            ) else if (frame >= keys[keys.size - 1]) // Если кадр после последнего
            keyframe = getRawKeyframe(timelineKeyframes, keys[keys.size - 1]) else for (i in 1 until keys.size) {
            // Остальные кадры
            if (keys[i].toDouble() == frame) {
                keyframe = getRawKeyframe(timelineKeyframes, keys[i])
                break
            } else if (keys[i] > frame) {
                keyframe = getRawKeyframe(timelineKeyframes, frame, keys[i], keys[i - 1])
                break
            }
        }
        return keyframe?.let { convertToNormalKeyframe(it) }
    }

    private fun convertToNormalKeyframe(keyframe: RawKeyframe): Keyframe {
        val rot = QuaternionRotation.fromAxisAngleSequence(
            AxisAngleSequence(
                AxisReferenceFrame.RELATIVE,
                AxisSequence.YXZ,
                keyframe.rot.y,
                keyframe.rot.x,
                keyframe.rot.z
            )
        )
        return Keyframe(keyframe.pos, rot, keyframe.bend)
    }

    private fun getRawKeyframe(timelineKeyframes: Map<String, TimelineKeyframe>, frame: Int): RawKeyframe {
        val timelineKeyframe = timelineKeyframes[frame.toString()]!!
        val posX = timelineKeyframe.posX
        val posY = timelineKeyframe.posZ
        val posZ = timelineKeyframe.posY
        val pos = Vector3D.of(posX / 16.0f, posY / 16.0f, posZ / 16.0f)
        val rotX = timelineKeyframe.rotX
        val rotY = timelineKeyframe.rotZ
        val rotZ = timelineKeyframe.rotY
        val rot = Vector3D.of(Math.toRadians(rotX), Math.toRadians(rotY), Math.toRadians(rotZ))
        val bend = Math.toRadians(timelineKeyframe.bendAngleX)
        val transitionName = timelineKeyframe.transition ?: "linear"
        return RawKeyframe(pos, rot, bend, Ease[transitionName]!!)
    }

    private fun getRawKeyframe(
        timelineKeyframes: Map<String, TimelineKeyframe>,
        frame: Double,
        prev: Int,
        next: Int
    ): RawKeyframe {
        val keyframePrev = getRawKeyframe(timelineKeyframes, prev)
        val keyframeNext = getRawKeyframe(timelineKeyframes, next)
        val rawValue = (frame - prev) / (next - prev)
        val value = keyframePrev.transition.interpolate(rawValue)
        val pos = MathUtils.lerp(keyframePrev.pos, keyframeNext.pos, value)
        val rot = MathUtils.lerp(keyframePrev.rot, keyframeNext.rot, value)
        val bend = MathUtils.lerp(keyframePrev.bend, keyframeNext.bend, value)
        return RawKeyframe(pos, rot, bend, keyframePrev.transition)
    }
}