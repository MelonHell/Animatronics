package ru.melonhell.animatronics.core.utils.stat.math

import org.apache.commons.geometry.euclidean.threed.AffineTransformMatrix3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import kotlin.math.sqrt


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
