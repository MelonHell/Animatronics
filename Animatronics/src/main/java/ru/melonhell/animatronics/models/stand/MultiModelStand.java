package ru.melonhell.animatronics.models.stand;

import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import ru.melonhell.melonpacketlib.PacketEntityGroup;
import ru.melonhell.melonpacketlib.entities.PacketEntity;
import ru.melonhell.melonpacketlib.objects.PacketEntityEquipment;
import ru.melonhell.melonpacketlib.objects.metadata.ArmorStandMetadata;

public class MultiModelStand implements IModelStand {
    private final PacketEntity[] armorStands;
    private final PacketEntityEquipment emptyEquipment = new PacketEntityEquipment();
    @Getter
    private PacketEntityEquipment equipment = new PacketEntityEquipment();
    @Getter
    private ArmorStandMetadata metadata = new ArmorStandMetadata();
    @Getter
    private Location location;
    private int index = 0;

    public MultiModelStand(PacketEntityGroup group, Location location) {
        this(group, location, 6);
    }

    public MultiModelStand(PacketEntityGroup group, Location location, int size) {
        this.armorStands = new PacketEntity[size];
        this.location = location;
        for (int i = 0; i < armorStands.length; i++) {
            armorStands[i] = group.createEntity(location, EntityType.ARMOR_STAND);
        }
    }

    @Override
    public void setEquipment(PacketEntityEquipment equipment) {
        this.equipment = equipment;
        armorStands[getIndex(index + 2)].setEquipment(equipment);
    }

    @Override
    public void setMetadata(ArmorStandMetadata metadata) {
        this.metadata = metadata;
        armorStands[index].setMetadata(metadata);
    }

    @Override
    public void remove() {
        for (PacketEntity armorStand : armorStands) {
            armorStand.delete();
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

    @Override
    public void spawn() {
        for (int i = 0; i < armorStands.length; i++) {
            armorStands[i].spawn(location, metadata, (i == getIndex(index + 2)) ? equipment : emptyEquipment);
        }
    }

    @Override
    public void despawn() {
        for (PacketEntity armorStand : armorStands) {
            armorStand.deSpawn();
        }
    }

    private int getIndex(int index) {
        return (armorStands.length + index) % armorStands.length;
    }
}
