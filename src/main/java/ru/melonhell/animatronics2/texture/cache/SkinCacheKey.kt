package ru.melonhell.animatronics2.texture.cache

import ru.melonhell.animatronics2.texture.uv.UvConverterData

data class SkinCacheKey(
    val sourceSkinUrl: String,
    val uvConverterData: UvConverterData
)
