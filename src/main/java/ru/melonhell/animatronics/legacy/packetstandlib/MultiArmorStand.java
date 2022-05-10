package ru.melonhell.animatronics.legacy.packetstandlib;

import lombok.Getter;
import org.bukkit.Location;
import ru.spliterash.splib.packetStand.domain.PacketStand;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;

public class MultiArmorStand implements IPacketStand {
    private final PacketStand[] armorStands = new PacketStand[6];
    private int index = 0;
    private final StandEquipment emptyEquipment = new StandEquipment();
    @Getter
    private StandEquipment equipment = new StandEquipment();
    @Getter
    private StandMetadata metadata = new StandMetadata();
    @Getter
    private Location location;

    public MultiArmorStand(PacketStandGroup standGroup, Location location) {
        this.location = location;
        for (int i = 0; i < armorStands.length; i++) {
            armorStands[i] = standGroup.createStand(location);
        }
    }

    @Override
    public void setEquipment(StandEquipment equipment) {
        this.equipment = equipment;
        for (PacketStand armorStand : armorStands) {
            armorStand.setEquipment(equipment);
        }
    }

    @Override
    public void setMetadata(StandMetadata metadata) {
        this.metadata = metadata;
        for (PacketStand armorStand : armorStands) {
            armorStand.setMetadata(metadata);
        }
    }

    public void remove() {
        for (PacketStand armorStand : armorStands) {
            armorStand.delete();
        }
    }

    public void teleport(Location location) {
        this.location = location;
        index++;
        if (index == armorStands.length) index = 0;
        armorStands[index].teleport(location);
        armorStands[index].setMetadata(metadata);
        armorStands[index + 1 >= armorStands.length ? index + 1 - armorStands.length : index + 1].setEquipment(emptyEquipment);
        armorStands[index + 2 >= armorStands.length ? index + 2 - armorStands.length : index + 2].setEquipment(equipment);
    }

    @Override
    public void spawn() {
        for (PacketStand armorStand : armorStands) {
            armorStand.spawn();
        }
    }

    @Override
    public void despawn() {
        for (PacketStand armorStand : armorStands) {
            armorStand.deSpawn();
        }
    }
}
