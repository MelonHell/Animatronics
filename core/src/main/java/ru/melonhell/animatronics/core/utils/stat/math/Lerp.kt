package ru.melonhell.animatronics.core.utils.stat.math

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation
import ru.melonhell.animatronics.core.scene.animation.pose.MutablePose
import ru.melonhell.animatronics.core.scene.animation.pose.Pose
import ru.melonhell.animatronics.core.utils.data.Transform

fun lerp(x1: Double, x2: Double, value: Double) = x1 + (x2 - x1) * value

fun lerp(v1: Vector3D, v2: Vector3D, value: Double): Vector3D = Vector3D.of(
    lerp(v1.x, v2.x, value),
    lerp(v1.y, v2.y, value),
    lerp(v1.z, v2.z, value)
)

fun lerp(q1: QuaternionRotation, q2: QuaternionRotation, value: Double): QuaternionRotation =
    q1.slerp(q2).apply(value)


fun lerp(t1: Transform, t2: Transform, value: Double) =
    Transform(lerp(t1.position, t2.position, value), lerp(t1.rotation, t2.rotation, value))


fun lerp(p1: Pose, p2: Pose, value: Double): Pose {
    val pose = MutablePose(lerp(p1.charTransform, p2.charTransform, value))
    (p1.parts + p2.parts).forEach {
        pose[it] = lerp(p1[it], p2[it], value)
    }
    return pose
}