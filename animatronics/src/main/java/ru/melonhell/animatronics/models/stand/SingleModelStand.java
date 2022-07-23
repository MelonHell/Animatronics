//package ru.melonhell.animatronics.models.stand;
//
//import org.bukkit.Location;
//import ru.spliterash.splib.packetStand.domain.PacketEntityGroup;
//import ru.spliterash.splib.packetStand.domain.PacketStand;
//import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
//import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;
//
//public class SingleModelStand implements IModelStand {
//
//    private final PacketStand packetStand;
//
//    public SingleModelStand(PacketEntityGroup group, Location location) {
//        packetStand = group.createStand(location);
//    }
//
//    @Override
//    public void setEquipment(StandEquipment equipment) {
//        packetStand.setEquipment(equipment);
//    }
//
//    @Override
//    public StandEquipment getEquipment() {
//        return packetStand.getEquipment();
//    }
//
//    @Override
//    public void setMetadata(StandMetadata metadata) {
//        packetStand.setMetadata(metadata);
//    }
//
//    @Override
//    public StandMetadata getMetadata() {
//        return packetStand.getMetadata();
//    }
//
//    @Override
//    public void remove() {
//        packetStand.delete();
//    }
//
//    @Override
//    public void teleport(Location location) {
//        packetStand.teleport(location);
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
