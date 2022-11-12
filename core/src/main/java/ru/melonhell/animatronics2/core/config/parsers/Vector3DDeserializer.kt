package ru.melonhell.animatronics2.core.config.parsers

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer

@Component
class Vector3DDeserializer : SimpleModule("Vector3DDeserializer"), JacksonSerializer {
    init {
        addDeserializer(Vector3D::class.java, Vector3DDeserializer())
    }

    private inner class Vector3DDeserializer : StdDeserializer<Vector3D>(Vector3D::class.java) {
        override fun deserialize(parser: JsonParser, p1: DeserializationContext): Vector3D {
            val node = parser.readValueAsTree<JsonNode>()
            val (x, y, z) = node.asText().replace(" ", "").split(",")
            return Vector3D.of(x.toDouble(), y.toDouble(), z.toDouble())
        }
    }
}