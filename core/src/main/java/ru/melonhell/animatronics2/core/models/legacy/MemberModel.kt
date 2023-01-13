package ru.melonhell.animatronics2.core.models.legacy

import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.minecraft.data.PosRot

interface MemberModel {
    fun loadPose(pose: Map<String, PosRot>, location: AbsolutePosRot)

}
