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
import ru.melonhell.animatronics.utils.MathShit;
import ru.spliterash.splib.packetStand.domain.PacketStand;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.equipment.StandEquipment;
import ru.spliterash.splib.packetStand.domain.meta.StandMetadata;

public class MiniSkullModel implements ISkullModel {

    private final IPacketStand stand;
    @Getter
    private String texture;

    public MiniSkullModel(PacketStandGroup standGroup, Location location, EulerAngle eulerAngle) {
        StandPos standPos = generatePos(eulerAngle);
//        stand = standGroup.createStand(standPos.getNewLocation(location));
        stand = new SingleArmorStand(standGroup, standPos.getNewLocation(location));
        StandMetadata metadata = stand.getMetadata();
        metadata.setInvisible(true);
        metadata.setRightArmPose(standPos.getRotation());
        metadata.setMarker(true);
        metadata.setBasePlate(false);
        stand.setMetadata(metadata);
        StandEquipment equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HAND, new ItemStack(Material.PLAYER_HEAD));
        stand.setEquipment(equipment);
        stand.spawn();
    }

    public StandPos generatePos(EulerAngle eulerAngle) {
        // это вроде положение руки относительно стенда (константа)
        Vector def_arm_pos = new Vector(-0.5125, 0.345, 0.425);

        // тут мы указываем положение руки, но уже не константа
        Vector arm_pos = def_arm_pos.clone();

        // конвертируем майнкрафтовый угол в угол для арморстенда
        double[] angles = MathShit.convertXZYtoYZY(eulerAngle);
        double arm_rot_y = angles[0];
        double arm_rot_z = angles[1];
        double arm_rot_s = angles[2];

        // поворачиваем по Y
        double[] result_rotate_y = MathShit.polarRotate2D(arm_pos.getX(), arm_pos.getZ(), arm_rot_y);
        arm_pos.setX(result_rotate_y[0]);
        arm_pos.setZ(result_rotate_y[1]);

        // поворачиваем по Z
        double[] result_rotate_z = MathShit.polarRotate2D(arm_pos.getX(), arm_pos.getY(), arm_rot_z);
        arm_pos.setX(result_rotate_z[0]);
        arm_pos.setY(result_rotate_z[1]);

        // преобразовываем коорды
        // поизция стенда = позиция руки минус хуйня из констант и ещё добавляем смещение которое означает что-то типа длины руки
        Vector stand_pos = arm_pos.clone().subtract(def_arm_pos).add(new Vector(-0.2, -1.03, 0.425));

        // поворачиваем по S (Y2) (по сути поворот самого стенда)
        double[] result_rotate_s = MathShit.polarRotate2D(stand_pos.getX(), stand_pos.getZ(), arm_rot_s);
        stand_pos.setX(result_rotate_s[0]);
        stand_pos.setZ(result_rotate_s[1]);

        EulerAngle armPose = new EulerAngle(Math.toRadians(315), arm_rot_y + Math.toRadians(225), -arm_rot_z);
        return new StandPos(stand_pos, armPose, Math.toDegrees(arm_rot_s));
    }

    @Override
    public void teleport(Location location, EulerAngle eulerAngle) {
        StandPos standPos = generatePos(eulerAngle);
        StandMetadata metadata = stand.getMetadata();
        metadata.setRightArmPose(standPos.getRotation());
        stand.setMetadata(metadata);
        stand.teleport(standPos.getNewLocation(location));
    }

    @Override
    public void setTexture(String texture) {
        this.texture = texture;
        StandEquipment equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HAND, HeadUtils.getHead(texture, null, null, null));
        stand.setEquipment(equipment);
    }

    @Override
    public void remove() {
        stand.remove();
    }
}
