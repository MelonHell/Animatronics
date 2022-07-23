package ru.melonhell.animatronics.models.stand;

import org.bukkit.Location;
import ru.melonhell.melonpacketlib.objects.PacketEntityEquipment;
import ru.melonhell.melonpacketlib.objects.metadata.ArmorStandMetadata;

public interface IModelStand {

    void setEquipment(PacketEntityEquipment equipment);

    PacketEntityEquipment getEquipment();

    void setMetadata(ArmorStandMetadata metadata);

    ArmorStandMetadata getMetadata();

    void remove();

    void teleport(Location location);

    Location getLocation();

    void spawn();

    void despawn();
}
