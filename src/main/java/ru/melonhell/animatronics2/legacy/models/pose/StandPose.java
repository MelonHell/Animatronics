package ru.melonhell.animatronics2.legacy.models.pose;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;

@Getter
@Setter
@NoArgsConstructor
public class StandPose extends Pose {
    protected QuaternionRotation headRot = QuaternionRotation.identity();
    protected QuaternionRotation bodyRot = QuaternionRotation.identity();
    protected QuaternionRotation lLegRot = QuaternionRotation.identity();
    protected QuaternionRotation rLegRot = QuaternionRotation.identity();
    protected QuaternionRotation lArmRot = QuaternionRotation.identity();
    protected QuaternionRotation rArmRot = QuaternionRotation.identity();
}
