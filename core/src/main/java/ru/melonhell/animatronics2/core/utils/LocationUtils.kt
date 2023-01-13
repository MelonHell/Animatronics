package ru.melonhell.animatronics2.core.utils

import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot

interface LocationUtils {
    fun getGroundLocation(location: AbsolutePosRot): AbsolutePosRot
}