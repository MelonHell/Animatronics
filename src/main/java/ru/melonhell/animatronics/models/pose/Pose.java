package ru.melonhell.animatronics.models.pose;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

@Getter
@Setter
@NoArgsConstructor
public class Pose {
    protected Vector charPos = new Vector();
    protected EulerAngle charRot = new EulerAngle(0, 0, 0);
}
