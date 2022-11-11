package ru.melonhell.animatronics2.bukkit.texture.uv

data class UvConverterAction(
    val srcMinX: Int,
    val srcMinY: Int,
    val srcMaxX: Int,
    val srcMaxY: Int,
    val resMinX: Int,
    val resMinY: Int,
    val resMaxX: Int,
    val resMaxY: Int,
    val rotate: Double = 0.0,
    val mirror: Mirror = Mirror.NONE
) {
    enum class Mirror {
        NONE,
        HORIZONTAL,
        VERTICAL
    }
}