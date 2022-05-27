package ru.melonhell.animatronics.models.pose;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.bukkit.util.EulerAngle;

@Getter
@Setter
@NoArgsConstructor
public class StandPose extends Pose {
    protected Rotation headRot = Rotation.IDENTITY;
    protected Rotation bodyRot = Rotation.IDENTITY;
    protected Rotation lLegRot = Rotation.IDENTITY;
    protected Rotation rLegRot = Rotation.IDENTITY;
    protected Rotation lArmRot = Rotation.IDENTITY;
    protected Rotation rArmRot = Rotation.IDENTITY;
}
