//package ru.melonhell.animatronics.models.stand;
//
//import lombok.Getter;
//import org.bukkit.Location;
//import org.bukkit.entity.ArmorStand;
//import org.bukkit.entity.EntityType;
//import org.bukkit.inventory.EntityEquipment;
//import ru.melonhell.entitylib.EntityFactory;
//import ru.melonhell.melonpacketlib.PacketEntityGroup;
//import ru.melonhell.melonpacketlib.entities.PacketEntity;
//import ru.melonhell.melonpacketlib.objects.PacketEntityEquipment;
//import ru.melonhell.melonpacketlib.objects.metadata.ArmorStandMetadata;
//
//public class DoubleModelStand implements IModelStand {
//    private boolean isFirst = true;
//    private final ArmorStand armorStand1;
//    private final ArmorStand armorStand2;
//    @Getter
//    private EntityEquipment equipment = new PacketEntityEquipment();
//    private final PacketEntityEquipment emptyEquipment = new PacketEntityEquipment();
//    @Getter
//    private Location location;
//
//    public DoubleModelStand(EntityFactory entityFactory, Location location) {
//        this.location = location;
//        armorStand1 = (ArmorStand) entityFactory.spawnEntity(location, EntityType.ARMOR_STAND);
//        armorStand2 = (ArmorStand) entityFactory.spawnEntity(location, EntityType.ARMOR_STAND);
//    }
//
//    @Override
//    public void setEquipment(PacketEntityEquipment equipment) {
//        this.equipment = equipment;
//        if (isFirst) {
//            armorStand1.setEquipment(equipment);
//        } else {
//            armorStand2.setEquipment(equipment);
//        }
//    }
//
//    @Override
//    public void setMetadata(ArmorStandMetadata metadata) {
//        this.metadata = metadata;
//    }
//
//    @Override
//    public void remove() {
//        armorStand1.remove();
//        armorStand2.remove();
//    }
//
//    @Override
//    public void teleport(Location location) {
//        this.location = location;
//        isFirst = !isFirst;
//        if (isFirst) {
//            armorStand2.spawn(location, metadata, emptyEquipment);
//            armorStand1.setEquipment(equipment);
//        } else {
//            armorStand1.spawn(location, metadata, emptyEquipment);
//            armorStand2.setEquipment(equipment);
//        }
//    }
//
//    @Override
//    public void spawn() {
//        armorStand1.spawn(location, metadata, equipment);
////        armorStand2.spawn();
//    }
//
//    @Override
//    public void despawn() {
//        armorStand1.deSpawn();
//        armorStand2.deSpawn();
//    }
//}
