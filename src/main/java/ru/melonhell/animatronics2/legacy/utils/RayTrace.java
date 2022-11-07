package ru.melonhell.animatronics2.legacy.utils;

import lombok.experimental.UtilityClass;
import org.bukkit.Location;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;


@UtilityClass
public class RayTrace {

    public Location getPosition(Location origin, Vector direction, double blocksAway) {
        return origin.clone().add(direction.clone().multiply(blocksAway));
    }

    public Double worldRayTraceBlocks(Location origin, Vector direction, double max, double skip) {
        Location newOrigin = getPosition(origin, direction, skip);
        try {
            RayTraceResult rtr = newOrigin.getWorld().rayTraceBlocks(newOrigin, direction, max - skip);
            if (rtr == null) return null;
            return newOrigin.distance(rtr.getHitPosition().toLocation(newOrigin.getWorld()));
        } catch (NoSuchMethodError e) {
            for (int i = 0; i < max * 10; i++) {
                Location pos = getPosition(newOrigin, direction, i / 10.0);
                if (!pos.getBlock().isEmpty() && !pos.getBlock().isLiquid()) {
                    return i - 1 / 10.0;
                }
            }
        }
        return null;
    }
}
