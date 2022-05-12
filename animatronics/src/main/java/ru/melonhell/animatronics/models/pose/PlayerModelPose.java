package ru.melonhell.animatronics.models.pose;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

@Getter
@Setter
@NoArgsConstructor
public class PlayerModelPose extends StandPose {
    protected Vector headPos = new Vector();
    protected Vector bodyPos = new Vector();
    protected Vector lLegPos = new Vector();
    protected Vector rLegPos = new Vector();
    protected Vector lArmPos = new Vector();
    protected Vector rArmPos = new Vector();
    @Deprecated
    protected EulerAngle dickRot = new EulerAngle(0, 0, 0);

    protected double bodyBend = 0;
    protected double lLegBend = 0;
    protected double rLegBend = 0;
    protected double lArmBend = 0;
    protected double rArmBend = 0;
}
