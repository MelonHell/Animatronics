//package ru.melonhell.animatronics.models.stand;
//
//import org.bukkit.Location;
//import org.bukkit.entity.EntityType;
//import ru.melonhell.melonpacketlib.PacketEntityGroup;
//import ru.melonhell.melonpacketlib.entities.PacketEntity;
//import ru.melonhell.melonpacketlib.objects.PacketEntityEquipment;
//import ru.melonhell.melonpacketlib.objects.metadata.ArmorStandMetadata;
//
//public class SingleRespawnModelStand implements IModelStand {
//
//    private final PacketEntity packetStand;
//
//    public SingleRespawnModelStand(PacketEntityGroup group, Location location) {
//        packetStand = group.createEntity(location, EntityType.ARMOR_STAND);
//    }
//
//    @Override
//    public void setEquipment(PacketEntityEquipment equipment) {
//        packetStand.setEquipment(equipment);
//    }
//
//    @Override
//    public PacketEntityEquipment getEquipment() {
//        return packetStand.getEquipment();
//    }
//
//    @Override
//    public void setMetadata(ArmorStandMetadata metadata) {
//        packetStand.setMetadata(metadata);
//    }
//
//    @Override
//    public ArmorStandMetadata getMetadata() {
//        return (ArmorStandMetadata) packetStand.getMetadata();
//    }
//
//    @Override
//    public void remove() {
//        packetStand.delete();
//    }
//
//    @Override
//    public void teleport(Location location) {
//        packetStand.spawn(location, packetStand.getMetadata(), packetStand.getEquipment());
//    }
//
//    @Override
//    public Location getLocation() {
//        return packetStand.getLocation();
//    }
//
//    @Override
//    public void spawn() {
//        packetStand.spawn();
//    }
//
//    @Override
//    public void despawn() {
//        packetStand.deSpawn();
//    }
//}
