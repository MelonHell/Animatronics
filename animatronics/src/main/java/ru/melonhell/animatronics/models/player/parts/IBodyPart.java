package ru.melonhell.animatronics.models.player.parts;

import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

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
