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
import ru.melonhell.playerdummies.legacy.wbjhlib.HeadUtils;

public class Head {

    SimpleArmorStand entity;
    Location location;
    EulerAngle eulerAngle;

    public Head(Model model, Location loc) {
        construct(model, loc, new EulerAngle(0, 0, 0));
    }

    public Head(Model model, Location loc, EulerAngle angle) {
        construct(model, loc, angle);
    }

    void construct(Model model, Location loc, EulerAngle angle) {
        location = loc;
        eulerAngle = angle;

        Location spawn_pos = new Location(loc.getWorld(), 0, -1.5, 0).add(loc);

        ArmorStandMetadata meta = new ArmorStandMetadata();
        meta.setInvisible(true);
        meta.setHeadPose(angle);

        entity = new MultiArmorStand(model, spawn_pos, meta);

        ArmorStandEquipment equipment = entity.getEquipment();
        equipment.setHelmetItem(new ItemStack(Material.PLAYER_HEAD));
        entity.setEquipment(equipment);
    }

    public void move(Location loc, EulerAngle angle) {
        location = loc;
        eulerAngle = angle;

        Location spawnLoc = new Location(loc.getWorld(), 0, -1.435, 0, (float) Math.toDegrees(angle.getY()), 0).add(loc);

//		entity.setHeadPose(angle.setY(0));
        ArmorStandMetadata meta = entity.getMetadata();
        meta.setHeadPose(angle.setY(0));
        entity.setMetadata(meta);
        entity.teleport(spawnLoc);
    }

    public void remove() {
        entity.remove();
    }

    public void setTexture(String texture) {
        ArmorStandEquipment equipment = entity.getEquipment();
        equipment.setHelmetItem(HeadUtils.getHead(texture));
        entity.setEquipment(equipment);
    }
}
