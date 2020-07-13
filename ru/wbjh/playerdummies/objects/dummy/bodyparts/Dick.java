package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.funcs.Cleaner;
import ru.wbjh.playerdummies.funcs.NBT;
import ru.wbjh.playerdummies.funcs.PolarRotate;

public class Dick {
  ArmorStand entity;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  public Dick(Location loc, EulerAngle angle) {
    angle = angle.add(Math.toRadians(90.0D), 0.0D, 0.0D);
    this.location = loc;
    this.eulerAngle = angle;
    EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60.0D), angle.getY(), angle.getZ());
    Location spawn_pos = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, -0.12125D, 0.1475D), angle).add(loc).add(0.0D, -0.703125D, 0.0D);
    this.entity = (ArmorStand)loc.getWorld().spawn(spawn_pos, ArmorStand.class, stand -> {
          stand.setSilent(true);
          stand.setVisible(false);
        });
    Cleaner.addUUID(this.entity);
    this.entity.setCustomName("WBJH-DummyPart");
    this.entity.setGravity(false);
    this.entity.setSmall(true);
    this.entity.getEquipment().setHelmet(new ItemStack(Material.END_ROD));
    this.entity.setHeadPose(head_angle);
    NBT.armorStandBlockAllSlots(this.entity);
  }
  
  public void move(Location loc, EulerAngle angle) {
    angle = angle.add(Math.toRadians(90.0D), 0.0D, 0.0D);
    this.location = loc;
    this.eulerAngle = angle;
    Location spawnLoc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, -0.12125D, 0.1475D), angle).add(loc).add(0.0D, -0.703125D, 0.0D);
    this.entity.teleport(spawnLoc);
    EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60.0D), angle.getY(), angle.getZ());
    this.entity.setHeadPose(head_angle);
  }
  
  public void move(EulerAngle angle) {
    angle = angle.add(Math.toRadians(90.0D), 0.0D, 0.0D);
    this.eulerAngle = angle;
    EulerAngle head_angle = new EulerAngle(angle.getX() + Math.toRadians(-60.0D), angle.getY(), angle.getZ());
    this.entity.setHeadPose(head_angle);
  }
  
  public void remove() {
    Cleaner.removeUUID(this.entity);
    this.entity.remove();
  }
  
  public void hide(boolean isHidden) {
    if (isHidden) {
      this.entity.getEquipment().setHelmet(new ItemStack(Material.AIR));
    } else {
      this.entity.getEquipment().setHelmet(new ItemStack(Material.END_ROD));
    } 
  }
}
