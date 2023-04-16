package ru.melonhell.animatronics.core.utils.math

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.utils.data.Look
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.uma.common.internal.core.utiltypes.EntityLocation

fun EntityLocation.transformWithNoPitch() = Transform(Vector3D.of(x, y, z), Look(look.yaw, 0f).rotation)