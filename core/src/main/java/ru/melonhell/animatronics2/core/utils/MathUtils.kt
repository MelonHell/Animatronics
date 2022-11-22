package ru.melonhell.animatronics2.core.utils

import org.apache.commons.geometry.euclidean.threed.Vector3D

object MathUtils {
    // найти точку на отрезке от x1 до x2 со значением value
    @JvmStatic
    fun average(x1: Double, x2: Double, value: Double): Double {
        return x1 + (x2 - x1) * value
    }

    // то же самое для векторов
    @JvmStatic
    fun average(vector1: Vector3D, vector2: Vector3D, value: Double): Vector3D {
        return Vector3D.of(
            average(vector1.x, vector2.x, value),
            average(vector1.y, vector2.y, value),
            average(vector1.z, vector2.z, value)
        )
    }
}