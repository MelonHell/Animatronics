package ru.melonhell.animatronics2.legacy.models.pose;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.util.Vector;

@Getter
@Setter
@NoArgsConstructor
public class Pose {
    protected Vector charPos = new Vector();
    protected QuaternionRotation charRot = QuaternionRotation.identity();
}
