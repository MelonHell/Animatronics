package ru.melonhell.animatronics.core.utils.apacheGeometry

import org.apache.commons.geometry.euclidean.twod.Vector2D

operator fun Vector2D.plus(o: Vector2D) = Vector2D.of(x + o.x, y + o.y)
operator fun Vector2D.plus(o: Double) = Vector2D.of(x + o, y + o)
operator fun Vector2D.minus(o: Vector2D) = Vector2D.of(x - o.x, y - o.y)
operator fun Vector2D.minus(o: Double) = Vector2D.of(x - o, y - o)
operator fun Vector2D.times(o: Vector2D) = Vector2D.of(x * o.x, y * o.y)
operator fun Vector2D.times(o: Double) = Vector2D.of(x * o, y * o)
operator fun Vector2D.div(o: Vector2D) = Vector2D.of(x / o.x, y / o.y)
operator fun Vector2D.div(o: Double) = Vector2D.of(x / o, y / o)
operator fun Vector2D.unaryMinus() = Vector2D.of(-x, -y)