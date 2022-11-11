package ru.melonhell.animatronics2.bukkit.texture.skin

data class SkinData(
    val texture: String,
    val signature: String
) {
    val skinUrl get() = SkinDataConverter.textureToUrl(texture)
}
