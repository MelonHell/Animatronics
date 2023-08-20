package ru.melonhell.animatronics.core.scene.animation.reader.blockbench

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.json.JsonMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics.core.scene.animation.pose.MutablePose
import ru.melonhell.animatronics.core.scene.animation.pose.Pose
import ru.melonhell.animatronics.core.scene.animation.reader.AnimationReader
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.stat.math.lerp
import java.io.File

class BlockBenchAnimationReader(
    file: File,
    animationName: String,
    private val boneBinds: Map<String, String>,
) : AnimationReader {
    private val animationJson: BlockBenchAnimationJson
    override val duration: Int
    override val isCycle: Boolean

    private val animationSection: BlockBenchAnimationJson.Animation

    init {
        val mapper = JsonMapper.builder().configure(
            DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false
        ).build().apply {
            registerKotlinModule()
        }
        animationJson = mapper.readValue(file, BlockBenchAnimationJson::class.java)
        animationSection = animationJson.animations.first { it.name == animationName }
        duration = (animationSection.length * 1000).toInt()
        isCycle = animationSection.loop.lowercase() == "loop"
    }

    override fun getPoseAt(frameMillis: Long): Pose {
        val pose = MutablePose()
        val frameSecond = frameMillis / 1000.0
        for (bone in animationSection.animators.values) {
            val rot = getRotation(bone.keyframes, frameSecond) ?: QuaternionRotation.identity()
            val pos = getPosition(bone.keyframes, frameSecond)?.let {
                Vector3D.of(it.x / 16.0, it.y / 16.0, it.z / -16.0)
            } ?: Vector3D.ZERO

            val boneName = boneBinds[bone.name] ?: bone.name

            if (boneName.lowercase() == "char")
                pose.charTransform = Transform(pos, rot)
            else
                pose[boneName] = Transform(pos, rot)
        }
        return pose
    }

    private fun getRotation(
        keyframes: List<BlockBenchAnimationJson.Keyframe>,
        frameSecond: Double,
    ): QuaternionRotation? {
        return getVector(keyframes, frameSecond, "rotation")?.asRotation()
    }

    private fun getPosition(keyframes: List<BlockBenchAnimationJson.Keyframe>, frameSecond: Double): Vector3D? {
        return getVector(keyframes, frameSecond, "position")
    }

    private fun getVector(
        keyframes: List<BlockBenchAnimationJson.Keyframe>,
        frameSecond: Double,
        channel: String,
    ): Vector3D? {
        val keys = keyframes.stream()
            .filter { it.channel == channel }
            .sorted(Comparator.comparingDouble { it.time })
            .toList()

        // Если кадров тупа нет
        if (keys.isEmpty()) return null

        // Если кадр первый или единственный
        if (frameSecond <= keys.first().time || keys.size == 1)
            return getVector(keys.first())

        // Если кадр после последнего
        if (frameSecond >= keys.last().time)
            return getVector(keys.last())

        // Остальные кадры
        keys.forEachIndexed { index, key ->
            if (key.time == frameSecond)
                return getVector(key)
            if (key.time > frameSecond)
                return getVectorLerp(frameSecond, key, keys[index - 1]!!)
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

    private fun getVector(keyframe: BlockBenchAnimationJson.Keyframe): Vector3D {
        val (x, y, z) = keyframe.data_points.first()
        return Vector3D.of(x, y, z)
    }

    private fun getVectorLerp(
        frameSecond: Double,
        prevFrameName: BlockBenchAnimationJson.Keyframe,
        nextFrameName: BlockBenchAnimationJson.Keyframe,
    ): Vector3D {
        val keyframePrev = getVector(prevFrameName)
        val keyframeNext = getVector(nextFrameName)
        val prevFrameSecond = prevFrameName.time
        val nextFrameSecond = nextFrameName.time
        val value = (frameSecond - prevFrameSecond) / (nextFrameSecond - prevFrameSecond)
        return lerp(keyframePrev, keyframeNext, value)
    }
}