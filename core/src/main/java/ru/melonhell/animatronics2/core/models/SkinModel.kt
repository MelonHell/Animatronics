package ru.melonhell.animatronics2.core.models

import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

interface SkinModel : Model {
    var skin: Skin?
}