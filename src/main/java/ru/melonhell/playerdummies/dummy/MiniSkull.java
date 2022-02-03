package ru.melonhell.playerdummies.dummy;

import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.packetstandlib.armorstands.MultiArmorStand;
import ru.melonhell.packetstandlib.armorstands.SimpleArmorStand;
import ru.melonhell.packetstandlib.data.ArmorStandEquipment;
import ru.melonhell.packetstandlib.data.ArmorStandMetadata;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.funcs.MathShit;
import ru.melonhell.playerdummies.legacy.wbjhlib.HeadUtils;

public class MiniSkull {

    private final SimpleArmorStand armorStand;
    @Getter
    private boolean isActive = true;

    public MiniSkull(Model model, Location loc, EulerAngle angle) {
        armorStand = summon(model, loc, angle);
    }

    public SimpleArmorStand summon(Model model, Location loc, EulerAngle angle) {
        StandPos standPos = generatePos(angle);

        ArmorStandMetadata meta = new ArmorStandMetadata();
        meta.setInvisible(true);
        meta.setRightArmPose(standPos.getRotation());

        SimpleArmorStand as = new MultiArmorStand(model, standPos.getLocation(loc), meta);

        ArmorStandEquipment equipment = as.getEquipment();
        equipment.setMainHandItem(new ItemStack(Material.PLAYER_HEAD));
        as.setEquipment(equipment);

        return as;
    }

    public void remove() {
        armorStand.remove();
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
        ArmorStandMetadata meta = armorStand.getMetadata();
        meta.setRightArmPose(standPos.getRotation());
        armorStand.setMetadata(meta);
        armorStand.teleport(standPos.getLocation(loc));
    }

    public void setTexture(String texture) {
        ArmorStandEquipment equipment = armorStand.getEquipment();
        equipment.setMainHandItem(HeadUtils.getHead(texture));
        armorStand.setEquipment(equipment);
    }

    public void setActive(boolean active) {
        isActive = active;
        if (!active) {
            remove();
        }
    }
}