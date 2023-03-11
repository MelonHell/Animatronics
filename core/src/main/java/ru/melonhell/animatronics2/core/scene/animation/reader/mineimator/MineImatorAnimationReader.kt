package ru.melonhell.animatronics2.core.scene.animation.reader.mineimator

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.scene.animation.pose.MutablePose
import ru.melonhell.animatronics2.core.scene.animation.pose.Pose
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader
import ru.melonhell.animatronics2.core.utils.stat.MathUtils
import java.io.File

class MineImatorAnimationReader(
    file: File,
    private val charId: String,
    private val frames: Int,
    override val isCycle: Boolean
) : AnimationReader {
    private val miProjectJson: MiProjectJson

    private val tempo: Int

    init {
        val mapper = JsonMapper.builder().configure(
            DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false
        ).build().apply {
            registerKotlinModule()
        }
        miProjectJson = mapper.readValue(file, MiProjectJson::class.java)
        tempo = miProjectJson.project.tempo
    }

    override val duration: Int
        get() = frames * 1000 / tempo

    override fun getPoseAt(frameMillis: Long): Pose {
        val pose = MutablePose()
        val frame = frameMillis * tempo / 1000.0
        for (timeline in miProjectJson.timelines) {
            val keyframe = getFrame(frame, timeline.keyframes) ?: continue
            if (timeline.id == charId) {
                pose.charTransform = Transform(keyframe.pos, keyframe.rot)
            }
            if (timeline.type == "bodypart" && timeline.partOf == charId) {
                when (timeline.modelPartName) {
                    "head" -> {
                        pose["Head"] = Transform(keyframe.pos, keyframe.rot)
                    }

                    "body" -> {
                        pose["BodyBottom"] = Transform(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["bodyTop"] = Transform(Vector3D.ZERO, bendRot)
                    }

                    "left_leg" -> {
                        pose["LeftLegTop"] = Transform(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["LeftLegBottom"] = Transform(Vector3D.ZERO, bendRot)
                    }

                    "right_leg" -> {
                        pose["RightLegTop"] = Transform(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["RightLegBottom"] = Transform(Vector3D.ZERO, bendRot)
                    }

                    "left_arm" -> {
                        pose["LeftArmTop"] = Transform(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(-1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["LeftArmBottom"] = Transform(Vector3D.ZERO, bendRot)
                    }

                    "right_arm" -> {
                        pose["RightArmTop"] = Transform(keyframe.pos, keyframe.rot)
                        val bendRot = QuaternionRotation.fromAxisAngle(
                            Vector3D.of(-1.0, 0.0, 0.0),
                            keyframe.bend.coerceIn(0.0, Math.PI)
                        )
                        pose["RightArmBottom"] = Transform(Vector3D.ZERO, bendRot)
                    }
                }
            }
        }
        return pose
    }

    private fun getFrame(frame: Double, timelineKeyframes: Map<String, MiProjectJson.Keyframe>): MineImatorFrame? {
        val keys = timelineKeyframes.keys.stream()
            .map { it.toInt() }
            .sorted()
            .toList()

        // Если кадров тупа нет
        if (keys.isEmpty()) return null

        // Если кадр первый или единственный
        if (frame <= keys.first() || keys.size == 1)
            return getKeyframe(timelineKeyframes, keys.first()).convertToNormalKeyframe()

        // Если кадр после последнего
        if (frame >= keys.last())
            return getKeyframe(timelineKeyframes, keys.last()).convertToNormalKeyframe()

        // Остальные кадры
        keys.forEachIndexed { i, key ->
            if (key.toDouble() == frame)
                return getKeyframe(timelineKeyframes, key).convertToNormalKeyframe()
            if (key > frame)
                return getFrameLerp(timelineKeyframes, frame, key, keys[i - 1])
        }

        return null
    }

    private fun Vector3D.asRotation() = QuaternionRotation.fromAxisAngleSequence(
        AxisAngleSequence(
            AxisReferenceFrame.RELATIVE,
            AxisSequence.YXZ,
            Math.toRadians(y),
            Math.toRadians(x),
            Math.toRadians(z)
        )
    )

    private fun MineImatorKeyframe.convertToNormalKeyframe() = MineImatorFrame(pos, rot.asRotation(), bend)

    private fun getKeyframe(timelineKeyframes: Map<String, MiProjectJson.Keyframe>, frame: Int): MineImatorKeyframe {
        val timelineKeyframe = timelineKeyframes[frame.toString()]!!
        // не забываем менять Y и Z местами
        val posX = timelineKeyframe.posX
        val posY = timelineKeyframe.posZ
        val posZ = timelineKeyframe.posY
        val pos = Vector3D.of(posX / 16.0f, posY / 16.0f, posZ / 16.0f)
        val rotX = timelineKeyframe.rotX
        val rotY = timelineKeyframe.rotZ
        val rotZ = timelineKeyframe.rotY
        val rot = Vector3D.of(rotX, rotY, rotZ)
        val bend = Math.toRadians(timelineKeyframe.bendAngleX)
        val transitionName = timelineKeyframe.transition ?: "linear"
        return MineImatorKeyframe(pos, rot, bend, MineImatorEase[transitionName])
    }

    private fun getFrameLerp(
        timelineKeyframes: Map<String, MiProjectJson.Keyframe>,
        frame: Double,
        prev: Int,
        next: Int
    ): MineImatorFrame {
        val keyframePrev = getKeyframe(timelineKeyframes, prev)
        val keyframeNext = getKeyframe(timelineKeyframes, next)
        val rawValue = (frame - prev) / (next - prev)
        val value = keyframePrev.transition.interpolate(rawValue)
        val pos = MathUtils.lerp(keyframePrev.pos, keyframeNext.pos, value)
        val rot = MathUtils.lerp(keyframePrev.rot, keyframeNext.rot, value).asRotation()
        val bend = MathUtils.lerp(keyframePrev.bend, keyframeNext.bend, value)
        return MineImatorFrame(pos, rot, bend)
    }
}