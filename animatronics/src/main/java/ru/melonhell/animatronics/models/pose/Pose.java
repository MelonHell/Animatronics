package ru.melonhell.animatronics.models.pose;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.math.Rotation;

@Getter
@Setter
@NoArgsConstructor
public class Pose {
    protected Vector charPos = new Vector();
    protected Rotation charRot = Rotation.IDENTITY;
}
