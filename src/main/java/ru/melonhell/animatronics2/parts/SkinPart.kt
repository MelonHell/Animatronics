package ru.melonhell.animatronics2.parts

import ru.melonhell.animatronics2.texture.skin.skinImage.Skin

interface SkinPart : Part {
    fun setSkin(skin: Skin)
}