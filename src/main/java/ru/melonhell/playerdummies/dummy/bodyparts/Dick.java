package ru.melonhell.playerdummies.dummy.bodyparts;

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

@Deprecated
public class Dick {

    SimpleArmorStand entity;
    Location location;
    EulerAngle eulerAngle;

    public Dick(Model model, Location loc) {
        construct(model, loc, new EulerAngle(0, 0, 0));
    }

    public Dick(Model model, Location loc, EulerAngle angle) {
        construct(model, loc, angle);
    }

    void construct(Model model, Location loc, EulerAngle angle) {
        angle = angle.add(Math.toRadians(90), 0, 0);
        location = loc;
        eulerAngle = angle;

        EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60), angle.getY(), angle.getZ());
        Location spawn_pos = loc.clone().add(MathShit.polarRotate3D(0, (-6.88 + 3) / 32f, 4.72 / 32f, angle)).add(0, -0.703125, 0);

        ArmorStandMetadata meta = new ArmorStandMetadata();
        meta.setSmall(true);
        meta.setHeadPose(head_angle);
        meta.setInvisible(true);

        entity = new MultiArmorStand(model, spawn_pos, meta);
        ArmorStandEquipment equipment = entity.getEquipment();
        equipment.setHelmetItem(new ItemStack(Material.END_ROD));
        entity.setEquipment(equipment);
    }

    public void move(Location loc, EulerAngle angle) {
        angle = angle.add(Math.toRadians(90), 0, 0);
        location = loc;
        eulerAngle = angle;

        Location spawnLoc = loc.clone().add(MathShit.polarRotate3D(0, (-6.88 + 3) / 32f, 4.72 / 32f, angle)).add(0, -0.703125, 0);
        EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60), angle.getY(), angle.getZ());

        ArmorStandMetadata meta = entity.getMetadata();
        meta.setHeadPose(head_angle);
        entity.setMetadata(meta);

        entity.teleport(spawnLoc);
    }

    public void remove() {
        entity.remove();
    }
}
