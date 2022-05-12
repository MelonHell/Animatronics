package ru.melonhell.animatronics.legacy.animations;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.animation.reader.useful_shit.Ease;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Deprecated
public class Keyframe {
    private Vector pos;
    private EulerAngle rot;
    private double bend;
    private Ease.Transition transition;
}
