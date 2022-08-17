package ru.melonhell.animatronics.models.simple;

import org.bukkit.Location;
import ru.melonhell.animatronics.math.Rotation;

public interface ISkullModel {
    void teleport(Location location, Rotation eulerAngle);

    void setTexture(String texture);

    String getTexture();

    void remove();

    double getSize();
}
