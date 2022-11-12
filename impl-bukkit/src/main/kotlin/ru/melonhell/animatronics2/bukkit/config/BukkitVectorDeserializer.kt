package ru.melonhell.animatronics2.bukkit.config

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer

@Component
class BukkitVectorDeserializer : SimpleModule("BukkitVectorDeserializer"), JacksonSerializer {
    init {
        addDeserializer(Vector::class.java, BukkitVectorDeserializer())
    }

    private inner class BukkitVectorDeserializer : StdDeserializer<Vector>(Vector::class.java) {
        override fun deserialize(parser: JsonParser, p1: DeserializationContext): Vector {
            val node = parser.readValueAsTree<JsonNode>()
            val (x, y, z) = node.asText().replace(" ", "").split(",")
            return Vector(x.toDouble(), y.toDouble(), z.toDouble())
        }
    }
}