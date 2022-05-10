//package ru.melonhell.animatronics.legacy.packetstandlib;
//
//import lombok.Getter;
//import org.bukkit.Location;
//import org.bukkit.entity.Entity;
//import ru.melonhell.packetstandlib.data.PacketStandEquipment;
//import ru.melonhell.packetstandlib.data.PacketStandMetadata;
//import ru.melonhell.packetstandlib.model.Model;
//import ru.spliterash.splib.packetStand.domain.PacketStand;
//import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
//import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
//import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;
//
//import java.util.ArrayList;
//import java.util.Collection;
//import java.util.List;
//
//public class DoubleArmorStand implements IPacketStand {
//    private boolean isFirst = true;
//    private final PacketStand armorStand1;
//    private final PacketStand armorStand2;
//    @Getter
//    private StandEquipment equipment = new StandEquipment();
//    @Getter
//    private StandMetadata metadata = new StandMetadata();
//    @Getter
//    private Location location;
//
//    public DoubleArmorStand(PacketStandGroup standGroup, Location location) {
//        this.location = location;
//        armorStand1 = standGroup.createStand(location);
//        armorStand2 = standGroup.createStand(location);
//    }
//
//    @Override
//    public void setEquipment(StandEquipment equipment) {
//        this.equipment = equipment;
//        if (isFirst) {
//            armorStand1.setEquipment(equipment);
//        } else {
//            armorStand2.setEquipment(equipment);
//        }
//    }
//
//    @Override
//    public void setMetadata(StandMetadata metadata) {
//        this.metadata = metadata;
//        armorStand1.setMetadata(metadata);
//        armorStand2.setMetadata(metadata);
//    }
//
//    @Override
//    public void remove() {
//        armorStand1.delete();
//        armorStand2.delete();
//    }
//
//    @Override
//    public boolean teleport(Location location) {
//        this.location = location;
//        isFirst = !isFirst;
//        if (isFirst) {
//            armorStand2.respawnTeleport(location);
//            armorStand1.setEquipment();
//        } else {
//            armorStand1.respawnTeleport(location);
//            armorStand2.setEquipment();
//        }
//        return true;
//    }
//
//    @Override
//    public void spawn() {
//        armorStand1.spawn();
//        armorStand2.spawn();
//    }
//
//    @Override
//    public boolean setVehicle(Entity vehicle) {
//        return false;
//    }
//
//    @Override
//    public List<Entity> getPassengers() {
//        return new ArrayList<>();
//    }
//
//    @Override
//    public boolean setPassengers(Collection<Entity> passengers) {
//        return false;
//    }
//
//    @Override
//    public Entity getVehicle() {
//        return null;
//    }
//}
