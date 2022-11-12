package ru.melonhell.animatronics2.core.texture.skin

import ru.melonhell.animatronics2.core.utils.SkinDataConverterUtils

data class SkinData(
    val texture: String,
    val signature: String
) {
    val skinUrl get() = SkinDataConverterUtils.textureToUrl(texture)
}
