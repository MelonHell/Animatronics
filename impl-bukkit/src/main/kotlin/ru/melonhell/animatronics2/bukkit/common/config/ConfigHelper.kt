package ru.melonhell.animatronics2.bukkit.common.config

import org.bukkit.Color
import org.bukkit.util.Vector
import org.springframework.stereotype.Component

@Component
class ConfigHelper {
    @Suppress("PrivatePropertyName")
    private val VECTOR_PATTERN = " *, *".toRegex()

    fun hex2Color(colorStr: String): Color {
        return Color.fromRGB(
            Integer.valueOf(colorStr.substring(1, 3), 16),
            Integer.valueOf(colorStr.substring(3, 5), 16),
            Integer.valueOf(colorStr.substring(5, 7), 16)
        )
    }

    fun vecFromString(str: String): Vector {
        val cords = str.split(VECTOR_PATTERN, 3)
        require(cords.size == 3) { "Invalid position format, value $str" }
        return Vector(cords[0].toDouble(), cords[1].toDouble(), cords[2].toDouble())
    }
}