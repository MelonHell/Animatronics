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
    Vector charPos;
    Vector headPos;
    Vector bodyPos;
    Vector lLegPos;
    Vector rLegPos;
    Vector lArmPos;
    Vector rArmPos;

    EulerAngle charRot;
    EulerAngle headRot;
    EulerAngle bodyRot;
    EulerAngle lLegRot;
    EulerAngle rLegRot;
    EulerAngle lArmRot;
    EulerAngle rArmRot;
    EulerAngle dickRot;

    double bodyBend;
    double lLegBend;
    double rLegBend;
    double lArmBend;
    double rArmBend;
}
