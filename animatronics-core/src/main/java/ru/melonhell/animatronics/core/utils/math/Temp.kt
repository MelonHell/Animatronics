package ru.melonhell.animatronics.core.utils.math

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.craft.data.EntityLocation
import ru.melonhell.animatronics.core.craft.data.Look
import ru.melonhell.animatronics.core.craft.data.Transform

fun EntityLocation.transformWithNoPitch() = Transform(Vector3D.of(x, y, z), Look(look.yaw, 0f).rotation)