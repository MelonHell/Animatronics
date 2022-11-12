package ru.melonhell.animatronics2.core.config.parsers

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer
import ru.melonhell.animatronics2.core.data.PosRot

@Component
class PosRotDeserializer : SimpleModule("PosRotDeserializer"), JacksonSerializer {
    init {
        addDeserializer(PosRot::class.java, PosRotDeserializer())
    }

    private inner class PosRotDeserializer : StdDeserializer<PosRot>(PosRot::class.java) {
        override fun deserialize(parser: JsonParser, p1: DeserializationContext): PosRot {
            val split = parser.readValueAsTree<JsonNode>().asText().replace(" ", "").split("|")
            val (x, y, z) = split[0].split(",").map { it.toDouble() }
            val rotation = if (split.size == 2) {
                val (rotX, rotY, rotZ) = split[1].split(",").map { Math.toRadians(it.toDouble()) }
                QuaternionRotation.fromAxisAngleSequence(
                    AxisAngleSequence.createRelative(AxisSequence.XYZ, rotX, rotY, rotZ)
                )
            } else QuaternionRotation.identity()
            return PosRot(Vector3D.of(x, y, z), rotation)
        }
    }
}