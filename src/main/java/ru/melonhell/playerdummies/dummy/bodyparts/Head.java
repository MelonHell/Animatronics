package ru.melonhell.playerdummies.dummy.bodyparts;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.melonhell.meloncore.utils.HeadUtils;
import ru.melonhell.packetstandlib.armorstands.IPacketStand;
import ru.melonhell.packetstandlib.armorstands.MultiArmorStand;
import ru.melonhell.packetstandlib.model.Model;

public class Head {

    IPacketStand entity;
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

        entity = new MultiArmorStand(model, spawn_pos);
        entity.getMetadata().setInvisible(true);
        entity.getMetadata().setHeadPose(angle);
        entity.getMetadata().setMarker(true);
        entity.getMetadata().setBasePlate(false);
        entity.getEquipment().setItemWithoutPacket(EquipmentSlot.HEAD, new ItemStack(Material.PLAYER_HEAD));
        entity.spawn();
    }

    public void move(Location loc, EulerAngle angle) {
        location = loc;
        eulerAngle = angle;

        Location spawnLoc = new Location(loc.getWorld(), 0, -1.435, 0, (float) Math.toDegrees(angle.getY()), 0).add(loc);

        entity.getMetadata().setHeadPose(angle.setY(0));
        entity.setMetadata();
        entity.teleport(spawnLoc);
    }

    public void remove() {
        entity.remove();
    }

    public void setTexture(String texture) {
        entity.getEquipment().setItemWithoutPacket(EquipmentSlot.HEAD, HeadUtils.getHead(texture, null, null, null));
        entity.setEquipment();
    }
}
