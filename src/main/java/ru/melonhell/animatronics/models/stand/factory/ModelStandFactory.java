package ru.melonhell.animatronics.models.stand.factory;

import org.bukkit.Location;
import ru.melonhell.animatronics.models.stand.ModelStand;

public interface ModelStandFactory {
    ModelStand create(Location location);
}
