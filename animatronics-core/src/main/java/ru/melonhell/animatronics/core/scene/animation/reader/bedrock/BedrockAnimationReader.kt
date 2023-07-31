package ru.melonhell.animatronics.core.scene.animation.reader.bedrock

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import ru.melonhell.animatronics.core.scene.animation.pose.MutablePose
import ru.melonhell.animatronics.core.scene.animation.pose.Pose
import ru.melonhell.animatronics.core.scene.animation.reader.AnimationReader
import ru.melonhell.animatronics.core.utils.math.lerp
import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.utilts.math.ApacheQuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.math.toUma
import java.io.File

class BedrockAnimationReader(
    file: File,
    animationName: String
) : AnimationReader {
    private val animationJson: BedrockAnimationJson
    override val duration: Int
    override val isCycle: Boolean

    private val animationSection: BedrockAnimationJson.Animation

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

    override fun getPoseAt(frameMillis: Long): Pose {
        val pose = MutablePose()
        val frameSecond = frameMillis / 1000.0
        for (bone in animationSection.bones) {
            val rot = getRotation(bone.value.rotation, frameSecond) ?: QuaternionRotation.IDENTITY
            val pos = getVector(bone.value.position, frameSecond)?.let {
                Vector3D(it.x / 16.0, it.y / 16.0, it.z / -16.0)
            } ?: Vector3D.ZERO

            if (bone.key.lowercase() == "char")
                pose.charTransform = Transform(pos, rot)
            else
                pose[bone.key] = Transform(pos, rot)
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

        // Если кадров тупа нет
        if (keys.isEmpty()) return null

        // Если кадр первый или единственный
        if (frameSecond <= keys.first().toDouble() || keys.size == 1)
            return getVector(keyframes, keys.first())

        // Если кадр после последнего
        if (frameSecond >= keys.last().toDouble())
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

    private fun Vector3D.asRotation() = ApacheQuaternionRotation.fromAxisAngleSequence(
            AxisAngleSequence(
                AxisReferenceFrame.RELATIVE,
                AxisSequence.ZYX,
                Math.toRadians(-z),
                Math.toRadians(-y),
                Math.toRadians(x)
            )
        ).toUma()

    private fun getVector(keyframes: Map<String, List<Double>>, frameName: String): Vector3D {
        val (x, y, z) = keyframes[frameName]!!
        return Vector3D(x, y, z)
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
        return lerp(keyframePrev, keyframeNext, value)
    }
}