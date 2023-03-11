package ru.melonhell.animatronics2.core.utils.stat

import org.apache.commons.geometry.euclidean.threed.AffineTransformMatrix3D
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.scene.animation.pose.MutablePose
import ru.melonhell.animatronics2.core.scene.animation.pose.Pose
import kotlin.math.sqrt

object MathUtils {
    // найти точку на отрезке от x1 до x2 со значением value
    @JvmStatic
    fun lerp(x1: Double, x2: Double, value: Double) = x1 + (x2 - x1) * value

    // то же самое для векторов
    @JvmStatic
    fun lerp(vector1: Vector3D, vector2: Vector3D, value: Double) = Vector3D.of(
        lerp(vector1.x, vector2.x, value),
        lerp(vector1.y, vector2.y, value),
        lerp(vector1.z, vector2.z, value)
    )

    fun lerp(q1: QuaternionRotation, q2: QuaternionRotation, value: Double) =
        q1.slerp(q2).apply(value)

    @JvmStatic
    fun lerp(t1: Transform, t2: Transform, value: Double) =
        Transform(lerp(t1.position, t2.position, value), lerp(t1.rotation, t2.rotation, value))

    @JvmStatic
    fun lerp(p1: Pose, p2: Pose, value: Double): Pose {
        val pose = MutablePose(lerp(p1.charTransform, p2.charTransform, value))
        (p1.parts + p2.parts).forEach {
            pose[it] = lerp(p1[it], p2[it], value)
        }
        return pose
    }

    fun AffineTransformMatrix3D.toQuaternionRotation(): QuaternionRotation {
        val arr = this.toArray()

        //   0,   1,   2,   3,   4,   5,   6,   7,   8,   9,  10,  11
        // m00, m01, m02, m03, m10, m11, m12, m13, m20, m21, m22, m23

        val tr = arr[0] + arr[5] + arr[10]

        val w: Double
        val x: Double
        val y: Double
        val z: Double

        if (tr > 0) {
            val s = sqrt(tr + 1.0) * 2 // S=4*qw 
            w = 0.25 * s
            x = (arr[9] - arr[6]) / s
            y = (arr[2] - arr[8]) / s
            z = (arr[4] - arr[1]) / s
        } else if ((arr[0] > arr[5]) && (arr[0] > arr[10])) {
            val s = sqrt(1.0 + arr[0] - arr[5] - arr[10]) * 2 // S=4*qx
            w = (arr[9] - arr[6]) / s
            x = 0.25 * s
            y = (arr[1] + arr[4]) / s
            z = (arr[2] + arr[8]) / s
        } else if (arr[5] > arr[10]) {
            val s = sqrt(1.0 + arr[5] - arr[0] - arr[10]) * 2 // S=4*qy
            w = (arr[2] - arr[8]) / s
            x = (arr[1] + arr[4]) / s
            y = 0.25 * s
            z = (arr[6] + arr[9]) / s
        } else {
            val s = sqrt(1.0 + arr[10] - arr[0] - arr[5]) * 2 // S=4*qz
            w = (arr[4] - arr[1]) / s
            x = (arr[2] + arr[8]) / s
            y = (arr[6] + arr[9]) / s
            z = 0.25 * s
        }
        

//        val w: Double = sqrt(max(0.0, 1 + arr[0] + arr[5] + arr[10])) / 2
//        var x: Double = sqrt(max(0.0, 1 + arr[0] - arr[5] - arr[10])) / 2
//        var y: Double = sqrt(max(0.0, 1 - arr[0] + arr[5] - arr[10])) / 2
//        var z: Double = sqrt(max(0.0, 1 - arr[0] - arr[5] + arr[10])) / 2
//        x *= sign(x * (arr[9] - arr[6]))
//        y *= sign(y * (arr[2] - arr[8]))
//        z *= sign(z * (arr[4] - arr[1]))
        try {
            return QuaternionRotation.of(w, x, y, z)
        } catch (e: Exception) {
            println("Ашибка в toQuaternionRotation()")
            println("Матрица: $this")
            println("w: $w x: $x y: $y z: $z")
            throw e
        }
    }
}