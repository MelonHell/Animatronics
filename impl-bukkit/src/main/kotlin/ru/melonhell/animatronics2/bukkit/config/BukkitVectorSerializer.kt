package ru.melonhell.animatronics2.bukkit.config

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer

@Component
class BukkitVectorSerializer : JacksonSerializer<Vector>(Vector::class.java) {
    override fun serialize(value: Vector, gen: JsonGenerator) {
        gen.writeString("${value.x}, ${value.y}, ${value.z}")
    }

    override fun deserialize(parser: JsonParser): Vector {
        val text = parser.readValueAs(String::class.java)
        val (x, y, z) = text.replace(" ", "").split(",")
        return Vector(x.toDouble(), y.toDouble(), z.toDouble())
    }
}