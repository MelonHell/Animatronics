package ru.melonhell.playerdummies.dummy;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.melonhell.packetstandlib.armorstands.MultiArmorStand;
import ru.melonhell.packetstandlib.armorstands.SimpleArmorStand;
import ru.melonhell.packetstandlib.data.ArmorStandEquipment;
import ru.melonhell.packetstandlib.data.ArmorStandMetadata;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.funcs.MathShit;
import ru.melonhell.playerdummies.legacy.wbjhlib.HeadUtils;

public class MiniSkull {

    @Getter
    @AllArgsConstructor
    static class StandPos {
        Location location;
        EulerAngle rotation;
    }

    SimpleArmorStand armorStand;
    boolean isActive = true;

    public MiniSkull(Model model, Location loc, EulerAngle angle) {
        armorStand = summon(model, loc, angle);
    }

    public SimpleArmorStand summon(Model model, Location loc, EulerAngle angle) {
        StandPos standPos = generatePos(loc, angle);

        ArmorStandMetadata meta = new ArmorStandMetadata();
        meta.setInvisible(true);
        meta.setRightArmPose(standPos.getRotation());

        SimpleArmorStand as = new MultiArmorStand(model, standPos.getLocation(), meta);

        ArmorStandEquipment equipment = as.getEquipment();
        equipment.setMainHandItem(new ItemStack(Material.PLAYER_HEAD));
        as.setEquipment(equipment);

        return as;
    }

    public void remove() {
        armorStand.remove();
    }

    public StandPos generatePos(Location loc, EulerAngle angle) {
        // это вроде положение руки относительно стенда (константа)
        double def_arm_pos_x = -0.5125;
        double def_arm_pos_y = 0.345;
        double def_arm_pos_z = 0.425;

        // тут мы указываем положение руки, но уже не константа
        double arm_pos_x = def_arm_pos_x;
        double arm_pos_y = def_arm_pos_y;
        double arm_pos_z = def_arm_pos_z;

        // конвертируем майнкрафтовый угол в угол для арморстенда
        double[] angles = MathShit.convertXZYtoYZY(angle);
        double arm_rot_y = angles[0];
        double arm_rot_z = angles[1];
        double arm_rot_s = angles[2];

        // поворачиваем по Y
        double[] result_rotate_y = MathShit.polarRotate2D(arm_pos_x, arm_pos_z, arm_rot_y);
        arm_pos_x = result_rotate_y[0];
        arm_pos_z = result_rotate_y[1];

        // поворачиваем по Z
        double[] result_rotate_z = MathShit.polarRotate2D(arm_pos_x, arm_pos_y, arm_rot_z);
        arm_pos_x = result_rotate_z[0];
        arm_pos_y = result_rotate_z[1];

        // преобразовываем коорды
        // поизция стенда = позиция руки минус хуйня из констант и ещё добавляем смещение которое означает что-то типа длины руки
        double stand_pos_x = arm_pos_x - def_arm_pos_x - 0.2f;
        double stand_pos_y = arm_pos_y - def_arm_pos_y - 1.03f;
        double stand_pos_z = arm_pos_z - def_arm_pos_z + 0.425f;

        // поворачиваем по S (Y2) (по сути поворот самого стенда)
        double[] result_rotate_s = MathShit.polarRotate2D(stand_pos_x, stand_pos_z, arm_rot_s);
        stand_pos_x = result_rotate_s[0];
        stand_pos_z = result_rotate_s[1];

        Location teleport = new Location(loc.getWorld(), stand_pos_x, stand_pos_y, stand_pos_z).add(loc);
        teleport.setYaw((float) Math.toDegrees(arm_rot_s));
        EulerAngle armPose = new EulerAngle(Math.toRadians(315), arm_rot_y + Math.toRadians(225), -arm_rot_z);
        return new StandPos(teleport, armPose);
    }

    public void move(Location loc, EulerAngle angle) {
        if (!isActive) return;
        StandPos standPos = generatePos(loc, angle);
        ArmorStandMetadata meta = armorStand.getMetadata();
        meta.setRightArmPose(standPos.getRotation());
        armorStand.setMetadata(meta);
        armorStand.teleport(standPos.getLocation());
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

    public boolean isActive() {
        return isActive;
    }
}