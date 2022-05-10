package ru.melonhell.animatronics.legacy.packetstandlib;

import org.bukkit.Location;
import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;

public interface IPacketStand {

    void setEquipment(StandEquipment equipment);

    StandEquipment getEquipment();

    void setMetadata(StandMetadata metadata);

    StandMetadata getMetadata();

    void remove();

    void teleport(Location location);

    Location getLocation();

    void spawn();

    void despawn();
}
