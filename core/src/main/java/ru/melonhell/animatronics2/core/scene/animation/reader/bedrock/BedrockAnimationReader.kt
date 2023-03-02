package ru.melonhell.animatronics2.core.scene.animation.reader.bedrock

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
import ru.melonhell.animatronics2.core.utils.MathUtils
import java.io.File

class BedrockAnimationReader(
    file: File,
    animationName: String
) : AnimationReader {
    private val animationJson: BedrockAnimationJson
    override val duration: Int
    override val isCycle: Boolean

    private val animationSection: BedrockAnimationJson.AnimationSection

    init {
        val mapper = JsonMapper.builder().configure(
            DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false
        ).build().apply {
            registerKotlinModule()
        }
        animationJson = mapper.readValue(file, BedrockAnimationJson::class.java)
        animationSection = animationJson.animations[animationName]!!
        duration = (animationSection.animation_length * 1000).toInt()
        isCycle = animationSection.loop == "true"
    }

    override fun getPoseAt(frameMillis: Int): Pose {
        val pose = Pose()
        val frameSecond = frameMillis / 1000.0
        for (bone in animationSection.bones) {
            val rot = getRotation(bone.value.rotation, frameSecond) ?: QuaternionRotation.identity()
            val pos = getVector(bone.value.position, frameSecond)?.multiply(1.0 / -16.0) ?: Vector3D.ZERO
            val posRot = PosRot(pos, rot)

            when (bone.key) {
                "Char" -> pose["char"] = posRot
                "Head" -> pose["head"] = posRot
                "BodyBottom" -> pose["bodyBottom"] = posRot
                "BodyTop" -> pose["bodyTop"] = posRot
                "LeftLegTop" -> pose["leftLegTop"] = posRot
                "LeftLegBottom" -> pose["leftLegBottom"] = posRot
                "RightLegTop" -> pose["rightLegTop"] = posRot
                "RightLegBottom" -> pose["rightLegBottom"] = posRot
                "LeftArmTop" -> pose["leftArmTop"] = posRot
                "LeftArmBottom" -> pose["leftArmBottom"] = posRot
                "RightArmTop" -> pose["rightArmTop"] = posRot
                "RightArmBottom" -> pose["rightArmBottom"] = posRot
            }
        }
        return pose
    }

    private fun getRotation(keyframes: Map<String, List<Double>>, frameSecond: Double): QuaternionRotation? {
        return getVector(keyframes, frameSecond)?.asRotation()
    }

    private fun getVector(keyframes: Map<String, List<Double>>, frameSecond: Double): Vector3D? {
        val keys = keyframes.keys.stream()
            .sorted(Comparator.comparingDouble { it.toDouble() })
            .toList()

        if (keys.size == 0) return null

        if (frameSecond <= keys.first().toDouble() || keys.size == 1) // Если кадр первый или единственный
            return getVector(keyframes, keys.first())

        if (frameSecond >= keys.last().toDouble())  // Если кадр после последнего
            return getVector(keyframes, keys.last())

        // Остальные кадры
        keys.forEachIndexed { index, key ->
            if (key.toDouble() == frameSecond)
                return getVector(keyframes, key)
            if (key.toDouble() > frameSecond)
                return getVectorLerp(keyframes, frameSecond, key, keys[index - 1]!!)
        }

        return null
    }

    private fun Vector3D.asRotation() = QuaternionRotation.fromAxisAngleSequence(
        AxisAngleSequence(
            AxisReferenceFrame.RELATIVE,
            AxisSequence.ZYX,
            Math.toRadians(-z),
            Math.toRadians(-y),
            Math.toRadians(x)
        )
    )

    private fun getVector(keyframes: Map<String, List<Double>>, frameName: String): Vector3D {
        val (x, y, z) = keyframes[frameName]!!
        return Vector3D.of(x, y, z)
    }

    private fun getVectorLerp(
        keyframes: Map<String, List<Double>>,
        frameSecond: Double,
        prevFrameName: String,
        nextFrameName: String
    ): Vector3D {
        val keyframePrev = getVector(keyframes, prevFrameName)
        val keyframeNext = getVector(keyframes, nextFrameName)
        val prevFrameSecond = prevFrameName.toDouble()
        val nextFrameSecond = nextFrameName.toDouble()
        val value = (frameSecond - prevFrameSecond) / (nextFrameSecond - prevFrameSecond)
        return MathUtils.lerp(keyframePrev, keyframeNext, value)
    }
}