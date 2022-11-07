package ru.melonhell.animatronics2.legacy.models.stand.factory;

import org.bukkit.Location;
import ru.melonhell.animatronics2.legacy.models.stand.ModelStand;

public interface ModelStandFactory {
    ModelStand create(Location location);
}
