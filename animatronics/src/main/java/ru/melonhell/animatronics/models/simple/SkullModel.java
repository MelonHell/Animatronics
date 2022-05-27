package ru.melonhell.animatronics.models.simple;

import lombok.Getter;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.models.stand.DoubleModelStand;
import ru.melonhell.animatronics.models.stand.IModelStand;
import ru.melonhell.animatronics.models.stand.MultiModelStand;
import ru.melonhell.animatronics.models.stand.SingleModelStand;
import ru.melonhell.animatronics.utils.HeadUtils;
import ru.melonhell.animatronics.utils.MathShit;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;

public class SkullModel implements ISkullModel {

    private final IModelStand stand;
	@Getter
    private String texture;

    public SkullModel(PacketStandGroup standGroup, Location location, Rotation eulerAngle) {
        StandPos standPos = generatePos(eulerAngle);
//        stand = standGroup.createStand(standPos.getNewLocation(location));
        stand = new DoubleModelStand(standGroup, standPos.getNewLocation(location));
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

    public StandPos generatePos(Rotation rotation) {
        // TODO это пиздец костыль, надо пофиксить (он ещё и не работает, лол)
        EulerAngle eulerAngle = MathShit.convertRotationToXZY(rotation);
        eulerAngle = eulerAngle.setX(-eulerAngle.getX()).setZ(-eulerAngle.getZ());
        rotation = MathShit.convertZXYtoRotation(eulerAngle);

        double[] angles = MathShit.convertRotationToYZY(rotation);
        eulerAngle = new EulerAngle(0, angles[0], angles[1]);
        float yaw = (float) Math.toDegrees(angles[2]);
        Vector position = new Vector(0, -1.435, 0);
        return new StandPos(position, eulerAngle, yaw);
    }

    @Override
    public void teleport(Location location, Rotation eulerAngle) {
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
