package ru.melonhell.animatronics.core.utils.apacheGeometry

import org.apache.commons.geometry.euclidean.threed.Vector3D

operator fun Vector3D.plus(o: Vector3D) = Vector3D.of(x + o.x, y + o.y, z + o.z)
operator fun Vector3D.plus(o: Double) = Vector3D.of(x + o, y + o, z + o)
operator fun Vector3D.minus(o: Vector3D) = Vector3D.of(x - o.x, y - o.y, z - o.z)
operator fun Vector3D.minus(o: Double) = Vector3D.of(x - o, y - o, z - o)
operator fun Vector3D.times(o: Vector3D) = Vector3D.of(x * o.x, y * o.y, z * o.z)
operator fun Vector3D.times(o: Double) = Vector3D.of(x * o, y * o, z * o)
operator fun Vector3D.div(o: Vector3D) = Vector3D.of(x / o.x, y / o.y, z / o.z)
operator fun Vector3D.div(o: Double) = Vector3D.of(x / o, y / o, z / o)
operator fun Vector3D.unaryMinus() = Vector3D.of(-x, -y, -z)