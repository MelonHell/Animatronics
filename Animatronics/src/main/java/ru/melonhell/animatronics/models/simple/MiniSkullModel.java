package ru.melonhell.animatronics.models.simple;

import lombok.Getter;
import org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.math.MathShit;
import ru.melonhell.animatronics.math.Rotation;
import ru.melonhell.animatronics.models.stand.DoubleModelStand;
import ru.melonhell.animatronics.models.stand.IModelStand;
import ru.melonhell.animatronics.models.stand.MultiModelStand;
import ru.melonhell.animatronics.utils.HeadUtils;
import ru.melonhell.melonpacketlib.PacketEntityGroup;
import ru.melonhell.melonpacketlib.objects.PacketEntityEquipment;
import ru.melonhell.melonpacketlib.objects.metadata.ArmorStandMetadata;

public class MiniSkullModel implements ISkullModel {

    private final IModelStand stand;
    @Getter
    private Location location;
    @Getter
    private Rotation rotation;
    private StandPos standPos;
    @Getter
    private String texture;

    public MiniSkullModel(PacketEntityGroup group, Location location, Rotation rotation) {
        this.location = location;
        this.rotation = rotation;
        this.standPos = generatePos(rotation);
        stand = new MultiModelStand(group, standPos.getNewLocation(location));
        ArmorStandMetadata metadata = stand.getMetadata();
        metadata.setInvisible(true);
        metadata.setRightArmPose(standPos.getRotation());
        metadata.setMarker(true);
        metadata.setNoBasePlate(true);
        stand.setMetadata(metadata);
        PacketEntityEquipment equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HAND, new ItemStack(Material.PLAYER_HEAD));
        stand.setEquipment(equipment);
        stand.spawn();
    }

    // это вроде положение руки относительно стенда (константа)
    private final Vector def_arm_pos = new Vector(-0.5125, 0.345, 0.425);
    // то же самое но с каким-то смещением, уже не ебу каким
    private final Vector idk_shit = new Vector(-0.2, -1.03, 0.425);

    public StandPos generatePos(Rotation rotation) {
        // тут мы указываем положение руки, но уже не константа
        Vector arm_pos = def_arm_pos.clone();

        // конвертируем майнкрафтовый угол в угол для арморстенда
        double[] angles = rotation.getAngles(RotationOrder.YZY);
        double arm_rot_y = angles[0];
        double arm_rot_z = angles[1];
        double arm_rot_s = angles[2];

        Vector2D result_rotate;

        // поворачиваем по Y
        result_rotate = MathShit.polarRotate2D(arm_pos.getX(), arm_pos.getZ(), arm_rot_y);
        arm_pos.setX(result_rotate.getX());
        arm_pos.setZ(result_rotate.getY());

        // поворачиваем по Z
        result_rotate = MathShit.polarRotate2D(arm_pos.getX(), arm_pos.getY(), arm_rot_z);
        arm_pos.setX(result_rotate.getX());
        arm_pos.setY(result_rotate.getY());

        // преобразовываем коорды
        // поизция стенда = позиция руки минус хуйня из констант и ещё добавляем смещение которое означает что-то типа длины руки
        Vector stand_pos = arm_pos.clone().subtract(def_arm_pos).add(idk_shit);

        // поворачиваем по S (Y2) (по сути поворот самого стенда)
        result_rotate = MathShit.polarRotate2D(stand_pos.getX(), stand_pos.getZ(), arm_rot_s);
        stand_pos.setX(result_rotate.getX());
        stand_pos.setZ(result_rotate.getY());

        EulerAngle armPose = new EulerAngle(Math.toRadians(315), arm_rot_y + Math.toRadians(225), -arm_rot_z);
        return new StandPos(stand_pos, armPose, Math.toDegrees(arm_rot_s));
    }

    @Override
    public void teleport(Location location, Rotation rotation) {
        if (!rotation.equals(this.rotation)) {
            this.standPos = generatePos(rotation);
        }
        this.location = location;
        this.rotation = rotation;
        ArmorStandMetadata metadata = stand.getMetadata();
        metadata.setRightArmPose(standPos.getRotation());
        stand.setMetadata(metadata);
        stand.teleport(standPos.getNewLocation(location));
    }

    @Override
    public void setTexture(String texture) {
        this.texture = texture;
        PacketEntityEquipment equipment = stand.getEquipment();
        equipment.set(EquipmentSlot.HAND, HeadUtils.getHead(texture, null, null, null));
        stand.setEquipment(equipment);
    }

    @Override
    public void remove() {
        stand.remove();
    }

    @Override
    public double getSize() {
        return 0.25;
    }
}
