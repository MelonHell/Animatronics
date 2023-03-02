package ru.melonhell.animatronics2.core.scene.animation.reader.collada

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.dataformat.xml.XmlMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.apache.commons.geometry.euclidean.threed.AffineTransformMatrix3D
import ru.melonhell.animatronics2.core.minecraft.data.PosRot
import ru.melonhell.animatronics2.core.scene.animation.Pose
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReader
import ru.melonhell.animatronics2.core.utils.MathUtils.toQuaternionRotation
import java.io.File

class ColladaAnimationReader(
    file: File,
) : AnimationReader {
    override val duration: Int = 1000
    override val isCycle: Boolean = false

    private val colladaPojo: JsonNode

    init {
        val mapper = XmlMapper.builder().configure(
            DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false
        ).build().apply {
            registerKotlinModule()
        }
        colladaPojo = mapper.readTree(file)
    }

    override fun getPoseAt(millis: Int): Pose {
        val pose = Pose()

        val i = (millis / 50).coerceAtMost(100)

        val libraryAnimations = colladaPojo["library_animations"]["animation"]
        libraryAnimations.elements().forEach { animation ->
            val sourceNode = animation["source"][1]
            val floatArrayNode = sourceNode["float_array"][""]
            val text = floatArrayNode.asText()
            val doubles = text.split("\n", " ").filter { it.isNotEmpty() }.map { it.toDouble() }
            val matrix3D = AffineTransformMatrix3D.of(*doubles.subList(i * 16, i * 16 + 12).toDoubleArray())
            val rotation = matrix3D.toQuaternionRotation()
//            println("anim name: ${animation["name"].asText()}")
            when (animation["name"].asText()) {
                "SimplePlayer.arma" -> pose["char"] = PosRot(rotation = rotation)
                "Head" -> pose["head"] = PosRot(rotation = rotation)
                "Body" -> pose["bodyBottom"] = PosRot(rotation = rotation)
                "Chest" -> pose["bodyTop"] = PosRot(rotation = rotation)
                "Leg:Left:Upper" -> pose["leftLegTop"] = PosRot(rotation = rotation)
                "Leg:Left:Lower" -> pose["leftLegBottom"] = PosRot(rotation = rotation)
                "Leg:Right:Upper" -> pose["rightLegTop"] = PosRot(rotation = rotation)
                "Leg:Right:Lower" -> pose["rightLegBottom"] = PosRot(rotation = rotation)
                "Arm:Left:Upper" -> pose["leftArmTop"] = PosRot(rotation = rotation)
                "Arm:Left:Lower" -> pose["leftArmBottom"] = PosRot(rotation = rotation)
                "Arm:Right:Upper" -> pose["rightArmTop"] = PosRot(rotation = rotation)
                "Arm:Right:Lower" -> pose["rightArmBottom"] = PosRot(rotation = rotation)
            }

        }
        return pose
    }
}