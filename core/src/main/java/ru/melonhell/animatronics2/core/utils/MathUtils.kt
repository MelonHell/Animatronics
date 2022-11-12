package ru.melonhell.animatronics2.core.utils

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.twod.Vector2D
import kotlin.math.*

object MathUtils {
    // найти точку на отрезке от x1 до x2 со значением value
    fun average(x1: Double, x2: Double, value: Double): Double {
        return x1 + (x2 - x1) * value
    }

    // то же самое для векторов
    fun average(vector1: Vector3D, vector2: Vector3D, value: Double): Vector3D {
        val x = average(vector1.x, vector2.x, value)
        val y = average(vector1.y, vector2.y, value)
        val z = average(vector1.z, vector2.z, value)
        return Vector3D.of(x, y, z)
    }

    // найти координаты после вращения на rotate градусов
    fun polarRotate2D(x: Double, y: Double, rotate: Double): Vector2D {
        var newX = x
        var newY = y
        if (rotate % (Math.PI * 2) != 0.0) {
            val angle = atan2(newX, newY) - rotate
            val radius = sqrt(newX.pow(2.0) + newY.pow(2.0))
            newX = sin(angle) * radius
            newY = cos(angle) * radius
        }
        return Vector2D.of(newX, newY)
    }

    fun rotateY(vector: Vector3D, rotate: Double): Vector3D {
        val (newX, newZ) = polarRotate2D(vector.x, vector.z, rotate).toArray()
        return Vector3D.of(newX, vector.y, newZ)
    }
}