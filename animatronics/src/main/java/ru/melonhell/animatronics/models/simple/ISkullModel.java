package ru.melonhell.animatronics.models.simple;

import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;

public interface ISkullModel {
    void teleport(Location location, Rotation eulerAngle);

    void setTexture(String texture);

    String getTexture();

    void remove();

    double getSize();
}
