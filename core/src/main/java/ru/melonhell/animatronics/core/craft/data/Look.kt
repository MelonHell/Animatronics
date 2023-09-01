package ru.melonhell.animatronics.core.craft.data

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

data class Look(
    val yaw: Float = 0f,
    val pitch: Float = 0f
) {
    val rotation: QuaternionRotation by lazy { toRotation() }

    private fun toRotation(): QuaternionRotation {
        if (yaw == 0f && pitch == 0f) return QuaternionRotation.identity()
        if (yaw == 0f) return pitchRotation()
        if (pitch == 0f) return yawRotation()
        return yawRotation().multiply(pitchRotation())
    }

    private fun yawRotation() =
        QuaternionRotation.fromAxisAngle(Vector3D.Unit.MINUS_Y, Math.toRadians(yaw.toDouble()))
    private fun pitchRotation() =
        QuaternionRotation.fromAxisAngle(Vector3D.Unit.PLUS_X, Math.toRadians(pitch.toDouble()))
}