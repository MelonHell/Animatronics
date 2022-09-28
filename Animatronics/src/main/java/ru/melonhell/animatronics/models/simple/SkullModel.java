package ru.melonhell.animatronics.models.simple;

import lombok.Getter;
import org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.math.Rotation;
import ru.melonhell.animatronics.models.stand.ModelStand;
import ru.melonhell.animatronics.models.stand.factory.ModelStandFactory;
import ru.melonhell.animatronics.utils.HeadUtils;
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper;
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper;

public class SkullModel implements ISkullModel {

    private final ModelStand stand;
    @Getter
    private String texture;

    public SkullModel(ModelStandFactory modelStandFactory, Location location, Rotation eulerAngle) {
        StandPos standPos = generatePos(eulerAngle);
        stand = modelStandFactory.create(standPos.getNewLocation(location));
        ArmorStandMetadataWrapper metadata = stand.getMetadata();
        metadata.setNoGravity(true);
        metadata.setInvisible(true);
        metadata.setHeadPose(standPos.getRotation());
        metadata.setMarker(true);
        metadata.setNoBasePlate(true);
        stand.setMetadata(metadata);
        EntityEquipmentWrapper equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HEAD, new ItemStack(Material.PLAYER_HEAD));
        stand.setEquipment(equipment);
    }

    public StandPos generatePos(Rotation rotation) {
        double[] angles = rotation.getAngles(RotationOrder.XZY);
        EulerAngle eulerAngle = new EulerAngle(angles[0], 0, -angles[1]);
        float yaw = (float) Math.toDegrees(angles[2]);
        Vector position = new Vector(0, -1.435, 0);
        return new StandPos(position, eulerAngle, yaw);
    }

    @Override
    public void teleport(Location location, Rotation eulerAngle) {
        StandPos standPos = generatePos(eulerAngle);
        ArmorStandMetadataWrapper metadata = stand.getMetadata();
        metadata.setHeadPose(standPos.getRotation());
        stand.setMetadata(metadata);
        stand.teleport(standPos.getNewLocation(location));
    }

    @Override
    public void setTexture(String texture) {
        this.texture = texture;
        EntityEquipmentWrapper equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HEAD, HeadUtils.getHead(texture, null, null, null));
        stand.setEquipment(equipment);
    }

    @Override
    public void remove() {
        stand.remove();
    }

    @Override
    public double getSize() {
        return 0.5;
    }
}
