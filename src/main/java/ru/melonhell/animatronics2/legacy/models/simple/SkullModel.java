package ru.melonhell.animatronics2.legacy.models.simple;

import lombok.Getter;
import org.apache.commons.geometry.euclidean.threed.rotation.AxisAngleSequence;
import org.apache.commons.geometry.euclidean.threed.rotation.AxisReferenceFrame;
import org.apache.commons.geometry.euclidean.threed.rotation.AxisSequence;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.models.stand.ModelStand;
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory;
import ru.melonhell.animatronics2.legacy.utils.HeadUtils;
import ru.melonhell.meloncore.core.data.EntityEquipmentWrapper;
import ru.melonhell.meloncore.core.data.metadata.ArmorStandMetadataWrapper;

public class SkullModel implements ISkullModel {

    private final ModelStand stand;
    @Getter
    private String texture;

    public SkullModel(ModelStandFactory modelStandFactory, Location location, QuaternionRotation eulerAngle) {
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

    public StandPos generatePos(QuaternionRotation rotation) {
        AxisAngleSequence axisAngleSequence = rotation.toAxisAngleSequence(AxisReferenceFrame.RELATIVE, AxisSequence.XZY);
        EulerAngle eulerAngle = new EulerAngle(axisAngleSequence.getAngle1(), 0, -axisAngleSequence.getAngle2());
        float yaw = (float) Math.toDegrees(axisAngleSequence.getAngle3());
        Vector position = new Vector(0, -1.435, 0);
        return new StandPos(position, eulerAngle, yaw);
    }

    @Override
    public void teleport(Location location, QuaternionRotation eulerAngle) {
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
