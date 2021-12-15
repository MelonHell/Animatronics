package ru.melonhell.playerdummies.funcs;

import org.bukkit.Location;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public class RayTrace {

    public static Location getPosition(Location origin, Vector direction, double blocksAway) {
        return origin.clone().add(direction.clone().multiply(blocksAway));
    }

    public static Double worldRayTraceBlocks(Location origin, Vector direction, double max) {
        try {
            RayTraceResult rtr = origin.getWorld().rayTraceBlocks(origin, direction, max);
            if (rtr == null) return null;
            return origin.distance(rtr.getHitPosition().toLocation(origin.getWorld()));
        } catch (NoSuchMethodError e) {
            for (int i = 0; i < max * 10; i++) {
                Location pos = getPosition(origin, direction, i / 10.0);
                if (!pos.getBlock().isEmpty() && !pos.getBlock().isLiquid()) {
                    return i - 1 / 10.0;
                }
            }
        }
        return null;
    }
}
