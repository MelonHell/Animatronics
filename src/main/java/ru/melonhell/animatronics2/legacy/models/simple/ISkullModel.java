package ru.melonhell.animatronics2.legacy.models.simple;

import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.Location;

public interface ISkullModel {
    void teleport(Location location, QuaternionRotation eulerAngle);

    String getTexture();

    void setTexture(String texture);

    void remove();

    double getSize();
}
