package ru.melonhell.animatronics.models;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;

public interface IModel {
    void teleport(Location location, EulerAngle eulerAngle);
}
