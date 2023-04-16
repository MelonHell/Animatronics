package ru.melonhell.animatronics.core.utils.math

import ru.melonhell.animatronics.core.scene.animation.pose.MutablePose
import ru.melonhell.animatronics.core.scene.animation.pose.Pose
import ru.melonhell.uma.common.internal.core.utilts.data.math.QuaternionRotation
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.utilts.math.ApacheQuaternionRotation

fun lerp(x1: Double, x2: Double, value: Double) = x1 + (x2 - x1) * value

fun lerp(v1: Vector3D, v2: Vector3D, value: Double): Vector3D = Vector3D(
    lerp(v1.x, v2.x, value),
    lerp(v1.y, v2.y, value),
    lerp(v1.z, v2.z, value)
)

fun lerp(q1: QuaternionRotation, q2: QuaternionRotation, value: Double): QuaternionRotation {
    val q1a = ApacheQuaternionRotation.of(q1.qw, q1.qx, q1.qy, q1.qz)
    val q2a = ApacheQuaternionRotation.of(q2.qw, q2.qx, q2.qy, q2.qz)
    val resultApache = q1a.slerp(q2a).apply(value)
    return QuaternionRotation(resultApache.quaternion.x, resultApache.quaternion.y, resultApache.quaternion.z, resultApache.quaternion.w)
}


fun lerp(t1: Transform, t2: Transform, value: Double) =
    Transform(lerp(t1.position, t2.position, value), lerp(t1.rotation, t2.rotation, value))


fun lerp(p1: Pose, p2: Pose, value: Double): Pose {
    val pose = MutablePose(lerp(p1.charTransform, p2.charTransform, value))
    (p1.parts + p2.parts).forEach {
        pose[it] = lerp(p1[it], p2[it], value)
    }
    return pose
}