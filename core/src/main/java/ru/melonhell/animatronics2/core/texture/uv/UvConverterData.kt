package ru.melonhell.animatronics2.core.texture.uv

data class UvConverterData(
    val sourceSizeX: Int = 64,
    val sourceSizeY: Int = 64,
    val resultSizeX: Int = 64,
    val resultSizeY: Int = 64,
    val actions: List<UvConverterAction> = listOf(),
    val normalizePlayerSkin: Boolean = true
)
