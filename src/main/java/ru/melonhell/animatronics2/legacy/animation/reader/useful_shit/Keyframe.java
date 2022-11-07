package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.util.Vector;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Keyframe {
    private Vector pos = new Vector();
    private QuaternionRotation rot = QuaternionRotation.identity();
    private double bend = 0;
    private Ease.Transition transition = Ease.get("linear");
}
