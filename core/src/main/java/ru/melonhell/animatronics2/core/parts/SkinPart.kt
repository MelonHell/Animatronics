package ru.melonhell.animatronics2.core.parts

import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

interface SkinPart : Part {
    var skin: Skin?
}