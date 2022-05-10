package ru.melonhell.animatronics.models.simple;

import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.legacy.packetstandlib.IPacketStand;
import ru.melonhell.animatronics.legacy.packetstandlib.MultiArmorStand;
import ru.melonhell.animatronics.legacy.packetstandlib.SingleArmorStand;
import ru.melonhell.animatronics.utils.HeadUtils;
import ru.spliterash.splib.packetStand.domain.PacketStand;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;

public class SkullModel implements ISkullModel {

    private final IPacketStand stand;
	@Getter
    private String texture;

    public SkullModel(PacketStandGroup standGroup, Location location, EulerAngle eulerAngle) {
        StandPos standPos = generatePos(eulerAngle);
//        stand = standGroup.createStand(standPos.getNewLocation(location));
        stand = new SingleArmorStand(standGroup, standPos.getNewLocation(location));
        StandMetadata metadata = stand.getMetadata();
        metadata.setInvisible(true);
        metadata.setHeadPose(standPos.getRotation());
        metadata.setMarker(true);
        metadata.setBasePlate(false);
        stand.setMetadata(metadata);
        StandEquipment equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HEAD, new ItemStack(Material.PLAYER_HEAD));
        stand.setEquipment(equipment);
        stand.spawn();
    }

    public StandPos generatePos(EulerAngle eulerAngle) {
        float yaw = (float) Math.toDegrees(eulerAngle.getY());
        Vector position = new Vector(0, -1.435, 0);
        return new StandPos(position, eulerAngle.setY(0), yaw);
    }

    @Override
    public void teleport(Location location, EulerAngle eulerAngle) {
        StandPos standPos = generatePos(eulerAngle);
        StandMetadata metadata = stand.getMetadata();
        metadata.setHeadPose(standPos.getRotation());
        stand.setMetadata(metadata);
        stand.teleport(standPos.getNewLocation(location));
    }

    @Override
    public void setTexture(String texture) {
        this.texture = texture;
        StandEquipment equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HEAD, HeadUtils.getHead(texture, null, null, null));
        stand.setEquipment(equipment);
    }

    @Override
    public void remove() {
        stand.remove();
    }
}
