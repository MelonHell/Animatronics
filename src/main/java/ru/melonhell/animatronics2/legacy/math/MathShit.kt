package ru.melonhell.animatronics2.legacy.math

import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import org.apache.commons.geometry.euclidean.twod.Vector2D
import org.bukkit.util.EulerAngle
import org.bukkit.util.Vector

object MathShit {
    // найти точку на отрезке от x1 до x2 со значением value
    fun average(x1: Double, x2: Double, value: Double): Double {
        return x1 + (x2 - x1) * value
    }

    // то же самое для векторов
    fun average(vector1: Vector?, vector2: Vector?, value: Double): Vector {
        val x = average(vector1!!.x, vector2!!.x, value)
        val y = average(vector1.y, vector2.y, value)
        val z = average(vector1.z, vector2.z, value)
        return Vector(x, y, z)
    }

    // найти координаты после вращения на rotate градусов
    fun polarRotate2D(x: Double, y: Double, rotate: Double): Vector2D {
        var x = x
        var y = y
        if (rotate % (Math.PI * 2) != 0.0) {
            val angle = Math.atan2(x, y) - rotate
            val radius = Math.sqrt(Math.pow(x, 2.0) + Math.pow(y, 2.0))
            x = Math.sin(angle) * radius
            y = Math.cos(angle) * radius
        }
        return Vector2D.of(x, y)
    }

    fun polarRotate3D(vector: Vector, angle: QuaternionRotation): Vector {
        return polarRotate3D(vector.x, vector.y, vector.z, angle)
    }

    fun polarRotate3D(vector: Vector, angle: EulerAngle): Vector {
        return polarRotate3D(vector.x, vector.y, vector.z, angle)
    }

    fun polarRotate3D(x: Double, y: Double, z: Double, rot: QuaternionRotation): Vector {
        val angle = toEulerAngle(rot)
        return polarRotate3D(x, y, z, angle)
    }

    fun polarRotate3D(x: Double, y: Double, z: Double, angle: EulerAngle): Vector {
        var x = x
        var y = y
        var z = z
        var result_rotate: Vector2D
        // поворачиваем по X
        result_rotate = polarRotate2D(y, z, angle.x)
        y = result_rotate.x
        z = result_rotate.y
        // поворачиваем по Z
        result_rotate = polarRotate2D(x, y, angle.z)
        x = result_rotate.x
        y = result_rotate.y
        // поворачиваем по Y
        result_rotate = polarRotate2D(x, z, angle.y)
        x = result_rotate.x
        z = result_rotate.y
        return Vector(x, y, z)
    }

    // преобразователи разных систем координат
    fun toEulerAngle(rot: QuaternionRotation): EulerAngle {
        val axisAngleSequence = rot.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.XZY)
        return EulerAngle(axisAngleSequence.angle1, axisAngleSequence.angle3, axisAngleSequence.angle2)
    }

    fun convertZXYtoRotation(angle: Vector?): QuaternionRotation {
        return QuaternionRotation.fromAxisAngleSequence(
            AxisAngleSequence(
                AxisReferenceFrame.RELATIVE,
                AxisSequence.ZXY,
                angle!!.z,
                angle.x,
                angle.y
            )
        )
    }
}