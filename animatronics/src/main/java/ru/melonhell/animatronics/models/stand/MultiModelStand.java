//package ru.melonhell.animatronics.models.stand;
//
//import lombok.Getter;
//import org.bukkit.Location;
//import ru.spliterash.splib.packetStand.domain.PacketEntityGroup;
//import ru.spliterash.splib.packetStand.domain.PacketStand;
//import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
//import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;
//
//public class MultiModelStand implements IModelStand {
//    private final PacketStand[] armorStands;
//    private final StandEquipment emptyEquipment = new StandEquipment();
//    @Getter
//    private StandEquipment equipment = new StandEquipment();
//    @Getter
//    private StandMetadata metadata = new StandMetadata();
//    @Getter
//    private Location location;
//    private int index = 0;
//
//    public MultiModelStand(PacketEntityGroup group, Location location) {
//        this(group, location, 5);
//    }
//
//    public MultiModelStand(PacketEntityGroup group, Location location, int size) {
//        this.armorStands = new PacketStand[size];
//        this.location = location;
//        for (int i = 0; i < armorStands.length; i++) {
//            armorStands[i] = group.createStand(location);
//        }
//    }
//
//    @Override
//    public void setEquipment(StandEquipment equipment) {
//        this.equipment = equipment;
//        armorStands[getIndex(index + 2)].setEquipment(equipment);
//    }
//
//    @Override
//    public void setMetadata(StandMetadata metadata) {
//        this.metadata = metadata;
//        armorStands[index].setMetadata(metadata);
//    }
//
//    @Override
//    public void remove() {
//        for (PacketStand armorStand : armorStands) {
//            armorStand.delete();
//        }
//    }
//
//    @Override
//    public void teleport(Location location) {
//        this.location = location;
//        armorStands[index].teleport(location);
//        armorStands[getIndex(index + 1)].setEquipment(emptyEquipment);
//        armorStands[getIndex(index + 2)].setEquipment(equipment);
//        index = getIndex(index + 1);
//    }
//
//    @Override
//    public void spawn() {
//        for (PacketStand armorStand : armorStands) {
//            armorStand.spawn();
//        }
//    }
//
//    @Override
//    public void despawn() {
//        for (PacketStand armorStand : armorStands) {
//            armorStand.deSpawn();
//        }
//    }
//
//    private int getIndex(int index) {
//        return (armorStands.length + index) % armorStands.length;
//    }
//}
