package ru.melonhell.playerdummies.animations;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Pose {
    private Vector charPos = new Vector();
    private Vector headPos = new Vector();
    private Vector bodyPos = new Vector();
    private Vector lLegPos = new Vector();
    private Vector rLegPos = new Vector();
    private Vector lArmPos = new Vector();
    private Vector rArmPos = new Vector();

    private EulerAngle charRot = new EulerAngle(0, 0, 0);
    private EulerAngle headRot = new EulerAngle(0, 0, 0);
    private EulerAngle bodyRot = new EulerAngle(0, 0, 0);
    private EulerAngle lLegRot = new EulerAngle(0, 0, 0);
    private EulerAngle rLegRot = new EulerAngle(0, 0, 0);
    private EulerAngle lArmRot = new EulerAngle(0, 0, 0);
    private EulerAngle rArmRot = new EulerAngle(0, 0, 0);
    private EulerAngle dickRot = new EulerAngle(0, 0, 0);

    private double bodyBend = 0;
    private double lLegBend = 0;
    private double rLegBend = 0;
    private double lArmBend = 0;
    private double rArmBend = 0;
}
