package ru.melonhell.animatronics.animation.reader.useful_shit;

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
public class Keyframe {
    private Vector pos = new Vector();
    private EulerAngle rot = new EulerAngle(0, 0, 0);
    private double bend = 0;
    private Ease.Transition transition = Ease.get("linear");
}
