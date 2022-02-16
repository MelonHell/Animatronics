package ru.melonhell.playerdummies.dummy;

import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.meloncore.utils.HeadUtils;
import ru.melonhell.packetstandlib.armorstands.IPacketStand;
import ru.melonhell.packetstandlib.armorstands.MultiArmorStand;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.funcs.MathShit;

public class MiniSkull {

    private IPacketStand entity;
    @Getter
    private boolean isActive = true;

    public MiniSkull(Model model, Location loc, EulerAngle angle) {
        construct(model, loc, angle);
    }

    public void construct(Model model, Location loc, EulerAngle angle) {
        StandPos standPos = generatePos(angle);

        entity = new MultiArmorStand(model, standPos.getLocation(loc));
        entity.getMetadata().setInvisible(true);
        entity.getMetadata().setRightArmPose(standPos.getRotation());
        entity.getMetadata().setMarker(true);
        entity.getMetadata().setBasePlate(false);
        entity.getEquipment().setItemWithoutPacket(EquipmentSlot.HAND, new ItemStack(Material.PLAYER_HEAD));
        entity.spawn();
    }

    public void remove() {
        entity.remove();
    }

    public StandPos generatePos(EulerAngle angle) {
        // это вроде положение руки относительно стенда (константа)
        Vector def_arm_pos = new Vector(-0.5125, 0.345, 0.425);

        // тут мы указываем положение руки, но уже не константа
        Vector arm_pos = def_arm_pos.clone();

        // конвертируем майнкрафтовый угол в угол для арморстенда
        double[] angles = MathShit.convertXZYtoYZY(angle);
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

    public void move(Location loc, EulerAngle angle) {
        if (!isActive) return;
        StandPos standPos = generatePos(angle);
        entity.getMetadata().setRightArmPose(standPos.getRotation());
        entity.setMetadata();
        entity.teleport(standPos.getLocation(loc));
    }

    public void setTexture(String texture) {
        entity.getEquipment().setItemWithoutPacket(EquipmentSlot.HAND, HeadUtils.getHead(texture, null, null, null));
        entity.setEquipment();
    }

    public void setActive(boolean active) {
        isActive = active;
        if (!active) {
            remove();
        }
    }
}