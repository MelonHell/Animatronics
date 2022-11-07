package ru.melonhell.animatronics2.legacy.models.stand;

import org.bukkit.Location;
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper;
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper;

public interface ModelStand {

    EntityEquipmentWrapper getEquipment();

    void setEquipment(EntityEquipmentWrapper equipment);

    ArmorStandMetadataWrapper getMetadata();

    void setMetadata(ArmorStandMetadataWrapper metadata);

    void remove();

    void teleport(Location location);

    Location getLocation();
}
