package ru.melonhell.animatronics2.core.config.serializers

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer

@Component
class Vector3DSerializer : JacksonSerializer<Vector3D>(Vector3D::class.java) {
    override fun serialize(value: Vector3D, gen: JsonGenerator) {
        gen.writeString("${value.x}, ${value.y}, ${value.z}")
    }

    override fun deserialize(parser: JsonParser): Vector3D {
        val text = parser.readValueAs(String::class.java)
        val (x, y, z) = text.replace(" ", "").split(",")
        return Vector3D.of(x.toDouble(), y.toDouble(), z.toDouble())
    }
}