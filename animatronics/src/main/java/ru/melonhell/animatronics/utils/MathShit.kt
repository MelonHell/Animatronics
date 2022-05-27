package ru.melonhell.animatronics.utils

import org.apache.commons.math3.geometry.euclidean.threed.Rotation
import org.bukkit.util.EulerAngle
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D
import org.apache.commons.math3.geometry.euclidean.threed.RotationOrder
import org.apache.commons.math3.geometry.euclidean.threed.RotationConvention
import org.bukkit.Location
import org.bukkit.util.Vector
import kotlin.math.*

object MathShit {
    // найти точку на отрезке от x1 до x2 со значением value
    @JvmStatic
    fun average(x1: Double, x2: Double, value: Double): Double {
        return x1 + (x2 - x1) * value
    }

    // то же самое для углов
    @JvmStatic
    fun average(angle1: EulerAngle, angle2: EulerAngle, value: Double): EulerAngle {
        val x = average(angle1.x, angle2.x, value)
        val y = average(angle1.y, angle2.y, value)
        val z = average(angle1.z, angle2.z, value)
        return EulerAngle(x, y, z)
    }

    // то же самое для векторов
    @JvmStatic
    fun average(vector1: Vector, vector2: Vector, value: Double): Vector {
        val x = average(vector1.x, vector2.x, value)
        val y = average(vector1.y, vector2.y, value)
        val z = average(vector1.z, vector2.z, value)
        return Vector(x, y, z)
    }

    // найти координаты после вращения на rotate градусов
    @JvmStatic
    fun polarRotate2D(vector2D: Vector2D, rotate: Double): Vector2D {
        return polarRotate2D(vector2D.x, vector2D.y, rotate)
    }

    @JvmStatic
    fun polarRotate2D(x: Double, y: Double, rotate: Double): Vector2D {
        if (rotate % (Math.PI * 2) != 0.0) {
            val angle = atan2(x, y) - rotate
            val radius = sqrt(x.pow(2.0) + y.pow(2.0))
            val newX = sin(angle) * radius
            val newY = cos(angle) * radius
            return Vector2D(newX, newY)
        }
        return Vector2D(x, y)
    }

    @JvmStatic
    fun polarRotate3D(vector: Vector, angle: Rotation): Vector {
        return polarRotate3D(vector.x, vector.y, vector.z, angle)
    }

    @JvmStatic
    fun polarRotate3D(vector: Vector, angle: EulerAngle): Vector {
        return polarRotate3D(vector.x, vector.y, vector.z, angle)
    }

    @JvmStatic
    fun polarRotate3D(x: Double, y: Double, z: Double, rot: Rotation): Vector {
        val angle = convertRotationToXZY(rot)
        return polarRotate3D(x, y, z, angle)
    }

    @JvmStatic
    fun polarRotate3D(x: Double, y: Double, z: Double, angle: EulerAngle): Vector {
        var newX = x
        var newY = y
        var newZ = z
        // поворачиваем по X
        var resultRotate: Vector2D = polarRotate2D(newY, newZ, angle.x)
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
        return Vector(newX, newY, newZ)
    }

    @JvmStatic
    fun getCameraLoc(vector: Location, yaw: Double, pitch: Double, radius: Double): Location {
        val x = sin(Math.toRadians(yaw)) * radius * cos(Math.toRadians(pitch)) + vector.x
        val z = cos(Math.toRadians(yaw)) * -radius * cos(Math.toRadians(pitch)) + vector.z
        val y = sin(Math.toRadians(pitch)) * radius + vector.y
        return Location(vector.world, x, y, z)
    }

    // преобразователи разных систем координат
    @JvmStatic
    fun convertXZYtoYZY(angle: EulerAngle): DoubleArray {
        val rot = Rotation(
            RotationOrder.XZY,
            RotationConvention.VECTOR_OPERATOR,
            angle.x + 0.0001,
            angle.z + 0.0001,
            angle.y + 0.0001
        )
        return rot.getAngles(RotationOrder.YZY, RotationConvention.VECTOR_OPERATOR)
    }

    @JvmStatic
    fun convertRotationToYZY(angle: Rotation): DoubleArray {
        return TestMathShit.getAngles(angle, RotationOrder.YZY, RotationConvention.VECTOR_OPERATOR);
    }

    @JvmStatic
    fun convertZXYtoRotation(angle: EulerAngle): Rotation {
        return Rotation(
            RotationOrder.ZXY,
            RotationConvention.VECTOR_OPERATOR,
            angle.z + 0.0001,
            angle.x + 0.0001,
            angle.y + 0.0001
        )
    }

    @JvmStatic
    fun convertRotationToXZY(rot: Rotation): EulerAngle {
        val angles = rot.getAngles(RotationOrder.XZY, RotationConvention.VECTOR_OPERATOR)
        return EulerAngle(angles[0], angles[2], angles[1])
    }

    @JvmStatic
    fun convertZXYtoXZY(angle: EulerAngle): EulerAngle {
        return convertRotationToXZY(convertZXYtoRotation(angle))
    }

    // повернуть хуйню сначала на angle1 а потом на angle2, крч, если просто сложить углы, будет хуйня. надо сначала повернуть, а потом повернуть ещё раз, это крч разные вещи, так надо
    @JvmStatic
    fun sum(angle1: EulerAngle, angle2: EulerAngle): EulerAngle {
        val rot1 = Rotation(
            RotationOrder.XZY,
            RotationConvention.VECTOR_OPERATOR,
            angle1.x + 0.0001,
            angle1.z + 0.0001,
            angle1.y + 0.0001
        )
        val rot2 = Rotation(
            RotationOrder.XZY,
            RotationConvention.VECTOR_OPERATOR,
            angle2.x + 0.0001,
            angle2.z + 0.0001,
            angle2.y + 0.0001
        )
        val rot3 = rot1.applyTo(rot2)
        val angles = rot3.getAngles(RotationOrder.XZY, RotationConvention.VECTOR_OPERATOR)
        return EulerAngle(angles[0], angles[2], angles[1])
    }
}