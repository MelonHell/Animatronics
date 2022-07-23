//package ru.melonhell.animatronics.models.stand;
//
//import org.bukkit.Bukkit;
//import org.bukkit.Location;
//import org.bukkit.Material;
//import ru.melonhell.animatronics.init.AnimatronicsPlugin;
//import ru.spliterash.splib.packetStand.domain.PacketEntityGroup;
//import ru.spliterash.splib.packetStand.domain.PacketFallingBlock;
//import ru.spliterash.splib.packetStand.domain.PacketStand;
//import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
//import ru.spliterash.splib.packetStand.domain.meta.FallingBlockMetadata;
//import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;
//
//import java.util.Collections;
//
//public class FallingBlockModelStand implements IModelStand {
//
//    private final PacketStand packetStand;
//    private final PacketFallingBlock vehicle;
//    private Location location;
//
//    public FallingBlockModelStand(PacketEntityGroup group, Location location) {
//        packetStand = group.createStand(location);
//        vehicle = group.createFallingBlock(location, Bukkit.createBlockData(Material.BARRIER));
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
//        vehicle.delete();
//    }
//
//    @Override
//    public void teleport(Location location) {
//        this.location = location;
//        vehicle.teleport(location.clone().add(0, -1, 0));
//        packetStand.setRotation(location.getYaw(), location.getPitch());
//    }
//
//    @Override
//    public Location getLocation() {
//        return location;
//    }
//
//    @Override
//    public void spawn() {
//        packetStand.spawn();
//        FallingBlockMetadata vehicleMetadata = vehicle.getMetadata();
//        vehicleMetadata.setNoGravity(true);
//        vehicle.setMetadata(vehicleMetadata);
//        vehicle.spawn();
//        Bukkit.getScheduler().runTaskLater(AnimatronicsPlugin.getPlugin(AnimatronicsPlugin.class), () -> {
//            vehicle.setPassengers(Collections.singleton(packetStand.getEntityId()));
//        }, 10);
//    }
//
//    @Override
//    public void despawn() {
//        packetStand.deSpawn();
//        vehicle.deSpawn();
//    }
//}
