package ru.melonhell.animatronics2.legacy.models.simple;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;

@Getter
@AllArgsConstructor
public class StandPos {
    private Vector position;
    private EulerAngle rotation;
    private double yaw;

    public Location getNewLocation(Location location) {
        Location result = location.clone();
        result.add(position);
        result.setYaw((float) yaw);
        return result;
    }
}