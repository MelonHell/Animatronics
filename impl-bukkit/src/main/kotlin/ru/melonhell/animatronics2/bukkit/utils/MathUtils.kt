package ru.melonhell.animatronics2.bukkit.utils

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.apache.commons.geometry.euclidean.twod.Vector2D
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector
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

    fun polarRotate3D(vector: Vector3D, angle: QuaternionRotation): Vector3D {
        return polarRotate3D(vector.x, vector.y, vector.z, angle)
    }

    fun polarRotate3D(vector: Vector3D, angle: Vector3D): Vector3D {
        return polarRotate3D(vector.x, vector.y, vector.z, angle)
    }

    fun polarRotate3D(x: Double, y: Double, z: Double, rot: QuaternionRotation): Vector3D {
        val angle = toEulerAngle(rot)
        return polarRotate3D(x, y, z, angle)
    }

    fun polarRotate3D(x: Double, y: Double, z: Double, angle: Vector3D): Vector3D {
        var newX = x
        var newY = y
        var newZ = z
        // поворачиваем по X
        var resultRotate = polarRotate2D(newY, newZ, angle.x)
        newY = resultRotate.x
        newZ = resultRotate.y
        // поворачиваем по Z
        resultRotate = polarRotate2D(newX, newY, angle.z)
        newX = resultRotate.x
        newY = resultRotate.y
        // поворачиваем по Y
        resultRotate = polarRotate2D(newX, newZ, angle.y)
        newX = resultRotate.x
        newZ = resultRotate.y
        return Vector3D.of(newX, newY, newZ)
    }

    // преобразователи разных систем координат
    fun toEulerAngle(rot: QuaternionRotation): Vector3D {
        val axisAngleSequence = rot.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.XZY)
        return Vector3D.of(axisAngleSequence.angle1, axisAngleSequence.angle3, axisAngleSequence.angle2)
    }

    fun convertZXYtoRotation(angle: Vector3D): QuaternionRotation {
        return QuaternionRotation.fromAxisAngleSequence(
            AxisAngleSequence(
                AxisReferenceFrame.RELATIVE,
                AxisSequence.ZXY,
                angle.z,
                angle.x,
                angle.y
            )
        )
    }
}