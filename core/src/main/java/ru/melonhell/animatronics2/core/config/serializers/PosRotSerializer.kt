package ru.melonhell.animatronics2.core.config.serializers

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer
import ru.melonhell.animatronics2.core.minecraft.data.Transform

@Component
class PosRotSerializer : JacksonSerializer<Transform>(Transform::class.java) {
    override fun serialize(value: Transform, gen: JsonGenerator) {
        val (angleX, angleY, angleZ) = value.rotation.toRelativeAxisAngleSequence(AxisSequence.XYZ).angles
        gen.writeString("${value.position.x}, ${value.position.y}, ${value.position.z} | $angleX, $angleY, $angleZ")
    }

    override fun deserialize(parser: JsonParser): Transform {
        val text = parser.readValueAs(String::class.java)
        val split = text.replace(" ", "").split("|")
        val (x, y, z) = split[0].split(",").map { it.toDouble() }
        val rotation = if (split.size == 2) {
            val (rotX, rotY, rotZ) = split[1].split(",").map { Math.toRadians(it.toDouble()) }
            QuaternionRotation.fromAxisAngleSequence(
                AxisAngleSequence.createRelative(AxisSequence.XYZ, rotX, rotY, rotZ)
            )
        } else QuaternionRotation.identity()
        return Transform(Vector3D.of(x, y, z), rotation)
    }
}