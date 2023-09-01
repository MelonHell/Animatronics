package ru.melonhell.animatronics.core.utils.apacheGeometry

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.twod.Vector2D

val Vector3D.xy get() = Vector2D.of(x, y)
val Vector3D.xz get() = Vector2D.of(x, z)
val Vector3D.yz get() = Vector2D.of(y, z)