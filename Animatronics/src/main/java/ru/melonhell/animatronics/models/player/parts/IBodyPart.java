package ru.melonhell.animatronics.models.player.parts;

import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.math.Rotation;

public interface IBodyPart {
    Location getLocation();

    void setLocation(Location location);

    Rotation getRotation();

    void setRotation(Rotation rotation);

    Vector getAxis();

    void setAxis(Vector axis);

    void remove();

    void update();
}
