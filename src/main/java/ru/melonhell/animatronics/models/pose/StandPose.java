package ru.melonhell.animatronics.models.pose;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.util.EulerAngle;

@Getter
@Setter
@NoArgsConstructor
public class StandPose extends Pose {
    protected EulerAngle headRot = new EulerAngle(0, 0, 0);
    protected EulerAngle bodyRot = new EulerAngle(0, 0, 0);
    protected EulerAngle lLegRot = new EulerAngle(0, 0, 0);
    protected EulerAngle rLegRot = new EulerAngle(0, 0, 0);
    protected EulerAngle lArmRot = new EulerAngle(0, 0, 0);
    protected EulerAngle rArmRot = new EulerAngle(0, 0, 0);
}
