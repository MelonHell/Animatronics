package ru.melonhell.animatronics2.legacy.models.player.parts;

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public interface IBodyPart {
    Location getLocation();

    void setLocation(Location location);

    QuaternionRotation getRotation();

    void setRotation(QuaternionRotation rotation);

    Vector getAxis();

    void setAxis(Vector axis);

    void remove();

    void update();
}
