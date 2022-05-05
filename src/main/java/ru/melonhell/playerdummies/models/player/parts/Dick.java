package ru.melonhell.playerdummies.models.player.parts;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.melonhell.packetstandlib.armorstands.IPacketStand;
import ru.melonhell.packetstandlib.armorstands.MultiArmorStand;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.funcs.MathShit;

@Deprecated
public class Dick {

    IPacketStand entity;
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

        entity = new MultiArmorStand(model, spawn_pos);
        entity.getMetadata().setSmall(true);
        entity.getMetadata().setHeadPose(head_angle);
        entity.getMetadata().setInvisible(true);
        entity.getMetadata().setMarker(true);
        entity.getMetadata().setBasePlate(false);
        entity.getEquipment().setItemWithoutPacket(EquipmentSlot.HEAD, new ItemStack(Material.END_ROD));
        entity.spawn();
    }

    public void move(Location loc, EulerAngle angle) {
        angle = angle.add(Math.toRadians(90), 0, 0);
        location = loc;
        eulerAngle = angle;

        Location spawnLoc = loc.clone().add(MathShit.polarRotate3D(0, (-6.88 + 3) / 32f, 4.72 / 32f, angle)).add(0, -0.703125, 0);
        EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60), angle.getY(), angle.getZ());

        entity.getMetadata().setHeadPose(head_angle);
        entity.setMetadata();

        entity.teleport(spawnLoc);
    }

    public void remove() {
        entity.remove();
    }
}
