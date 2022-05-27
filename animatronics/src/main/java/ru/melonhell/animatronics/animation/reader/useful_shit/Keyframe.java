package ru.melonhell.animatronics.animation.reader.useful_shit;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Keyframe {
    private Vector pos = new Vector();
    private Rotation rot = Rotation.IDENTITY;
    private double bend = 0;
    private Ease.Transition transition = Ease.get("linear");
}
