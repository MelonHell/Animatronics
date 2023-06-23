//package ru.melonhell.animatronics.core.scene.animation.reader.collada
//
//import com.fasterxml.jackson.databind.DeserializationFeature
//import com.fasterxml.jackson.databind.JsonNode
//import com.fasterxml.jackson.dataformat.xml.XmlMapper
//import com.fasterxml.jackson.module.kotlin.registerKotlinModule
//import org.apache.commons.geometry.euclidean.threed.AffineTransformMatrix3D
//import ru.melonhell.animatronics.core.scene.animation.pose.MutablePose
//import ru.melonhell.animatronics.core.scene.animation.pose.Pose
//import ru.melonhell.animatronics.core.scene.animation.reader.AnimationReader
//import ru.melonhell.animatronics.core.utils.math.toQuaternionRotation
//import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
//import java.io.File
//
//class ColladaAnimationReader(
//    file: File,
//) : AnimationReader {
//    override val duration: Int = 1000
//    override val isCycle: Boolean = false
//
//    private val colladaPojo: JsonNode
//
//    init {
//        val mapper = XmlMapper.builder().configure(
//            DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false
//        ).build().apply {
//            registerKotlinModule()
//        }
//        colladaPojo = mapper.readTree(file)
//    }
//
//    override fun getPoseAt(frameMillis: Long): Pose {
//        val pose = MutablePose()
//
//        val i = (frameMillis / 50).coerceAtMost(100).toInt()
//
//        val libraryAnimations = colladaPojo["library_animations"]["animation"]
//        libraryAnimations.elements().forEach { animation ->
//            val sourceNode = animation["source"][1]
//            val floatArrayNode = sourceNode["float_array"][""]
//            val text = floatArrayNode.asText()
//            val doubles = text.split("\n", " ").filter { it.isNotEmpty() }.map { it.toDouble() }
//            val matrix3D = AffineTransformMatrix3D.of(*doubles.subList(i * 16, i * 16 + 12).toDoubleArray())
//            val rotation = matrix3D.toQuaternionRotation()
////            println("anim name: ${animation["name"].asText()}")
//            when (animation["name"].asText()) {
//                "SimplePlayer.arma" -> pose.charTransform = Transform(rotation = rotation)
//                "Head" -> pose["Head"] = Transform(rotation = rotation)
//                "Body" -> pose["BodyBottom"] = Transform(rotation = rotation)
//                "Chest" -> pose["BodyTop"] = Transform(rotation = rotation)
//                "Leg:Left:Upper" -> pose["LeftLegTop"] = Transform(rotation = rotation)
//                "Leg:Left:Lower" -> pose["LeftLegBottom"] = Transform(rotation = rotation)
//                "Leg:Right:Upper" -> pose["RightLegTop"] = Transform(rotation = rotation)
//                "Leg:Right:Lower" -> pose["RightLegBottom"] = Transform(rotation = rotation)
//                "Arm:Left:Upper" -> pose["LeftArmTop"] = Transform(rotation = rotation)
//                "Arm:Left:Lower" -> pose["LeftArmBottom"] = Transform(rotation = rotation)
//                "Arm:Right:Upper" -> pose["RightArmTop"] = Transform(rotation = rotation)
//                "Arm:Right:Lower" -> pose["RightArmBottom"] = Transform(rotation = rotation)
//            }
//
//        }
//        return pose
//    }
//}