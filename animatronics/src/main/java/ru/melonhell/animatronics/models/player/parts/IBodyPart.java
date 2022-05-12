package ru.melonhell.animatronics.models.player.parts;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

public interface IBodyPart {
    Location getLocation();

    void setLocation(Location location);

    EulerAngle getRotation();

    void setRotation(EulerAngle rotation);

    Vector getAxis();

    void setAxis(Vector axis);

    void remove();

    void update();
}
