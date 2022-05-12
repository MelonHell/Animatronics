package ru.melonhell.animatronics.models.simple;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;

public interface ISkullModel {
    void teleport(Location location, EulerAngle eulerAngle);

    void setTexture(String texture);

    String getTexture();

    void remove();
}
