package ru.melonhell.animatronics.core.utils

import ru.melonhell.skinlib.SkinProperty
import ru.melonhell.survival.api.SPlayer

fun SPlayer.getSkinProperty(): SkinProperty? {
    return skin()?.let { SkinProperty(it.textures(), it.signature()!!) }
}