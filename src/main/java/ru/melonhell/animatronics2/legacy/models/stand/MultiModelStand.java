package ru.melonhell.animatronics2.legacy.models.stand;

import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper;
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper;
import ru.melonhell.meloncore.entitylib.EntityFactory;
import ru.melonhell.meloncore.entitylib.entity.ElbArmorStand;

public class MultiModelStand implements ModelStand {
    private final ElbArmorStand[] armorStands;
    private final EntityEquipmentWrapper emptyEquipment = new EntityEquipmentWrapper();
    @Getter
    private EntityEquipmentWrapper equipment = new EntityEquipmentWrapper();
    @Getter
    private ArmorStandMetadataWrapper metadata = new ArmorStandMetadataWrapper();
    @Getter
    private Location location;
    private int index = 0;

    public MultiModelStand(EntityFactory entityFactory, Location location) {
        this(entityFactory, location, 6);
    }

    public MultiModelStand(EntityFactory entityFactory, Location location, int size) {
        this.armorStands = new ElbArmorStand[size];
        this.location = location;
        for (int i = 0; i < armorStands.length; i++) {
            armorStands[i] = (ElbArmorStand) entityFactory.spawnEntity(location, EntityType.ARMOR_STAND);
        }
    }

    @Override
    public void setEquipment(EntityEquipmentWrapper equipment) {
        this.equipment = equipment;
        armorStands[getIndex(index + 2)].setEquipment(equipment);
    }

    @Override
    public void setMetadata(ArmorStandMetadataWrapper metadata) {
        this.metadata = metadata;
        armorStands[index].setMetadata(metadata);
    }

    @Override
    public void remove() {
        for (ElbArmorStand armorStand : armorStands) {
            armorStand.remove();
        }
    }

    @Override
    public void teleport(Location location) {
        this.location = location;
        armorStands[index].teleport(location);
        armorStands[getIndex(index + 1)].setEquipment(emptyEquipment);
        armorStands[getIndex(index + 2)].setEquipment(equipment);
        index = getIndex(index + 1);
    }

    private int getIndex(int index) {
        return (armorStands.length + index) % armorStands.length;
    }
}
