package ru.melonhell.animatronics.models.stand;

import lombok.Getter;
import org.bukkit.Location;
import ru.spliterash.splib.packetStand.domain.PacketStand;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;

public class DoubleModelStand implements IModelStand {
    private boolean isFirst = true;
    private final PacketStand armorStand1;
    private final PacketStand armorStand2;
    @Getter
    private StandEquipment equipment = new StandEquipment();
    @Getter
    private StandMetadata metadata = new StandMetadata();
    @Getter
    private Location location;

    public DoubleModelStand(PacketStandGroup standGroup, Location location) {
        this.location = location;
        armorStand1 = standGroup.createStand(location);
        armorStand2 = standGroup.createStand(location);
    }

    @Override
    public void setEquipment(StandEquipment equipment) {
        this.equipment = equipment;
        if (isFirst) {
            armorStand1.setEquipment(equipment);
        } else {
            armorStand2.setEquipment(equipment);
        }
    }

    @Override
    public void setMetadata(StandMetadata metadata) {
        this.metadata = metadata;
        armorStand1.setMetadata(metadata);
        armorStand2.setMetadata(metadata);
    }

    @Override
    public void remove() {
        armorStand1.delete();
        armorStand2.delete();
    }

    @Override
    public void teleport(Location location) {
        this.location = location;
        isFirst = !isFirst;
        if (isFirst) {
            armorStand2.deSpawn();
            armorStand2.spawn();
            armorStand1.setEquipment(equipment);
        } else {
            armorStand1.deSpawn();
            armorStand1.spawn();
            armorStand2.setEquipment(equipment);
        }
    }

    @Override
    public void spawn() {
        armorStand1.spawn();
        armorStand2.spawn();
    }

    @Override
    public void despawn() {
        armorStand1.deSpawn();
        armorStand2.deSpawn();
    }
}
