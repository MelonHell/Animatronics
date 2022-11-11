package ru.melonhell.animatronics2.bukkit.parts

import ru.melonhell.animatronics2.bukkit.texture.skin.skinImage.Skin

interface SkinPart : Part {
    fun setSkin(skin: Skin)
}