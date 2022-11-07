package ru.melonhell.animatronics2.legacy.models.pose

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation

open class StandPose : Pose() {
    var headRot: QuaternionRotation = QuaternionRotation.identity()
    var bodyRot: QuaternionRotation = QuaternionRotation.identity()
    var lLegRot: QuaternionRotation = QuaternionRotation.identity()
    var rLegRot: QuaternionRotation = QuaternionRotation.identity()
    var lArmRot: QuaternionRotation = QuaternionRotation.identity()
    var rArmRot: QuaternionRotation = QuaternionRotation.identity()
}