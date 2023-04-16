package ru.melonhell.animatronics.core.utils.math

import ru.melonhell.uma.common.internal.core.utilts.data.craft.EntityLocation
import ru.melonhell.uma.common.internal.core.utilts.data.craft.Look
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D


fun EntityLocation.transformWithNoPitch() = Transform(Vector3D(x, y, z), Look(look.yaw, 0f).rotation)