package ru.melonhell.animatronics2.legacy.models.stand;

import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper;
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper;
import ru.melonhell.meloncore.entitylib.EntityFactory;
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand;

public class SingleModelStand implements ModelStand {

    private final ElbArmorStand packetStand;

    private EntityEquipmentWrapper equipment = new EntityEquipmentWrapper();
    private ArmorStandMetadataWrapper metadata = new ArmorStandMetadataWrapper();

    public SingleModelStand(EntityFactory entityFactory, Location location) {
        packetStand = (ElbArmorStand) entityFactory.spawnEntity(location, EntityType.ARMOR_STAND);
    }

    @Override
    public EntityEquipmentWrapper getEquipment() {
        return equipment;
    }

    @Override
    public void setEquipment(EntityEquipmentWrapper equipment) {
        this.equipment = equipment;
        packetStand.setEquipment(equipment);
    }

    @Override
    public ArmorStandMetadataWrapper getMetadata() {
        return metadata;
    }

    @Override
    public void setMetadata(ArmorStandMetadataWrapper metadata) {
        this.metadata = metadata;
        packetStand.setMetadata(metadata);
    }

    @Override
    public void remove() {
        packetStand.remove();
    }

    @Override
    public void teleport(Location location) {
        packetStand.teleport(location);
    }

    @Override
    public Location getLocation() {
        return packetStand.getLocation();
    }
}
