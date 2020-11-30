package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import net.minecraft.server.v1_16_R3.EnumItemSlot;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.funcs.PolarRotate;
import ru.wbjh.playerdummies.objects.dummy.PacketArmorStand;

public class Dick {
  PacketArmorStand entity;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  public Dick(Location loc, EulerAngle angle) {
    angle = angle.add(Math.toRadians(90.0D), 0.0D, 0.0D);
    this.location = loc;
    this.eulerAngle = angle;
    EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60.0D), angle.getY(), angle.getZ());
    Location spawn_pos = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, -0.12125D, 0.1475D), angle).add(loc).add(0.0D, -0.703125D, 0.0D);
    this.entity = new PacketArmorStand(spawn_pos);
    this.entity.stand1.setSmall(true);
    this.entity.stand2.setSmall(true);
    this.entity.setItem(EnumItemSlot.HEAD, new ItemStack(Material.END_ROD));
    this.entity.setHeadPose(head_angle);
  }
  
  public void move(Location loc, EulerAngle angle) {
    angle = angle.add(Math.toRadians(90.0D), 0.0D, 0.0D);
    this.location = loc;
    this.eulerAngle = angle;
    Location spawnLoc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, -0.12125D, 0.1475D), angle).add(loc).add(0.0D, -0.703125D, 0.0D);
    EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60.0D), angle.getY(), angle.getZ());
    this.entity.setHeadPose(head_angle);
    this.entity.teleport(spawnLoc);
  }
  
  public void remove() {
    this.entity.remove();
  }
}
