package ru.melonhell.animatronics2.legacy.animation.reader

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.bukkit.configuration.file.FileConfiguration
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.Ease
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.Keyframe
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.RawKeyframe
import ru.melonhell.animatronics2.legacy.math.MathShit
import ru.melonhell.animatronics2.legacy.models.pose.PlayerModelPose
import java.util.function.Consumer

class PlayerDummiesAnimReader(
    private val fc: FileConfiguration,
    override val frames: Int,
    override val isCycle: Boolean
) : IAnimReader {

    override val tempo: Int = fc.getInt("tempo")

    override fun getPose(frame: Int): PlayerModelPose {
        val tempo = if (fc["tempo"] != null) fc.getDouble("tempo") else 20.0
        val i = frame * tempo / 20.0
        val pose = PlayerModelPose()
        var keyframe: Keyframe? = getKeyframe("char", i)
        if (keyframe != null) {
            pose.charPos = keyframe.pos
            pose.charRot = keyframe.rot
        }
        keyframe = getKeyframe("head", i)
        if (keyframe != null) {
            pose.headPos = keyframe.pos
            pose.headRot = keyframe.rot
        }
        keyframe = getKeyframe("body", i)
        if (keyframe != null) {
            pose.bodyPos = keyframe.pos
            pose.bodyRot = keyframe.rot
            pose.bodyBend = keyframe.bend
        }
        keyframe = getKeyframe("lLeg", i)
        if (keyframe != null) {
            pose.lLegPos = keyframe.pos
            pose.lLegRot = keyframe.rot
            pose.lLegBend = keyframe.bend
        }
        keyframe = getKeyframe("rLeg", i)
        if (keyframe != null) {
            pose.rLegPos = keyframe.pos
            pose.rLegRot = keyframe.rot
            pose.rLegBend = keyframe.bend
        }
        keyframe = getKeyframe("lArm", i)
        if (keyframe != null) {
            pose.lArmPos = keyframe.pos
            pose.lArmRot = keyframe.rot
            pose.lArmBend = keyframe.bend
        }
        keyframe = getKeyframe("rArm", i)
        if (keyframe != null) {
            pose.rArmPos = keyframe.pos
            pose.rArmRot = keyframe.rot
            pose.rArmBend = keyframe.bend
        }
        return pose
    }

    private fun getKeyframe(bodyPart: String?, frame: Double): Keyframe? {
        val section = fc.getConfigurationSection(String.format("%s.keyframes", bodyPart)) ?: return null
        val keyframes_fc = section.getKeys(false)
        val keyframes: MutableList<Int> = ArrayList()
        keyframes_fc.forEach(Consumer { keyframe: String? -> keyframes.add(Integer.valueOf(keyframe)) })
        if (keyframes.size == 0) return null
        keyframes.sort()
        var keyframe: RawKeyframe? = null
        if (frame == 0.0 || keyframes.size == 1) // Если кадр первый или единственный
            keyframe = getRawKeyframe(bodyPart, keyframes[0])
        if (frame > keyframes[keyframes.size - 1]) // Если кадр после последнего
            keyframe = getRawKeyframe(bodyPart, keyframes[keyframes.size - 1])
        for (i in keyframes.indices) {
            // Остальные кадры
            if (keyframes[i] > frame) {
                keyframe = getRawKeyframe(bodyPart, frame, keyframes[i], keyframes[i - 1])
                break
            }
        }
        return keyframe?.let { convertZXYtoRotation(it) }
    }

    private fun convertZXYtoRotation(keyframe: RawKeyframe): Keyframe {
        val rot: QuaternionRotation = MathShit.convertZXYtoRotation(keyframe.rot)
        return Keyframe(keyframe.pos, rot, keyframe.bend, keyframe.transition)
    }

    private fun getRawKeyframe(bodyPart: String?, frame: Int): RawKeyframe {
        val path = String.format("%s.keyframes.%d.", bodyPart, frame)
        val posX = fc.getDouble(path + "posX")
        val posY = fc.getDouble(path + "posY")
        val posZ = fc.getDouble(path + "posZ")
        val pos = Vector(posX / 16.0f, posY / 16.0f, posZ / 16.0f)
        val rotX = fc.getDouble(path + "rotX")
        val rotY = fc.getDouble(path + "rotY")
        val rotZ = fc.getDouble(path + "rotZ")
        val rot = Vector(Math.toRadians(rotX), -Math.toRadians(rotY), Math.toRadians(rotZ))
        val bend = Math.toRadians(fc.getDouble(path + "bend", 0.0))
        val transitionName = fc.getString(path + "transition", "linear")!!
        return RawKeyframe(pos, rot, bend, Ease[transitionName]!!)
    }

    private fun getRawKeyframe(bodyPart: String?, frame: Double, prev: Int, next: Int): RawKeyframe {
        val keyframePrev = getRawKeyframe(bodyPart, prev)
        val keyframeNext = getRawKeyframe(bodyPart, next)
        val rawValue = (frame - prev) / (next - prev)
        val value = keyframePrev.transition.interpolate(rawValue)
        val pos: Vector = MathShit.average(keyframePrev.pos, keyframeNext.pos, value)
        val rot: Vector = MathShit.average(keyframePrev.rot, keyframeNext.rot, value)
        val bend: Double = MathShit.average(keyframePrev.bend, keyframeNext.bend, value)
        return RawKeyframe(pos, rot, bend, keyframePrev.transition)
    }
}