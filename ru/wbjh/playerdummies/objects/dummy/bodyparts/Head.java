package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.lang.reflect.Method;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.funcs.Cleaner;
import ru.wbjh.playerdummies.funcs.NBT;

public class Head {
  ArmorStand entity;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  public Head(Location loc, EulerAngle angle) {
    this.location = loc;
    this.eulerAngle = angle;
    Location spawn_pos = (new Location(loc.getWorld(), 0.0D, -1.5D, 0.0D)).add(loc);
    this.entity = (ArmorStand)loc.getWorld().spawn(spawn_pos, ArmorStand.class, stand -> {
          stand.setSilent(true);
          stand.setVisible(false);
        });
    Cleaner.addUUID(this.entity);
    this.entity.setCustomName("WBJH-DummyPart");
    this.entity.setGravity(false);
    this.entity.setHeadPose(angle);
    NBT.armorStandBlockAllSlots(this.entity);
  }
  
  public void move(Location loc, EulerAngle angle) {
    this.location = loc;
    this.eulerAngle = angle;
    Location spawnLoc = (new Location(loc.getWorld(), 0.0D, -1.5D, 0.0D)).add(loc);
    this.entity.teleport(spawnLoc);
    this.entity.setHeadPose(angle);
  }
  
  public void move(EulerAngle angle) {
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
  
  private ItemStack getCustomSkull(String url) {
    ItemStack head = new ItemStack(Material.PLAYER_HEAD);
    if (url.isEmpty())
      return head; 
    SkullMeta skullMeta = (SkullMeta)head.getItemMeta();
    GameProfile profile = new GameProfile(UUID.randomUUID(), null);
    profile.getProperties().put("textures", new Property("textures", url));
    try {
      Method mtd = skullMeta.getClass().getDeclaredMethod("setProfile", new Class[] { GameProfile.class });
      mtd.setAccessible(true);
      mtd.invoke(skullMeta, new Object[] { profile });
    } catch (IllegalAccessException|java.lang.reflect.InvocationTargetException|NoSuchMethodException ex) {
      ex.printStackTrace();
    } 
    head.setItemMeta((ItemMeta)skullMeta);
    return head;
  }
  
  public void setTexture(String texture) {
    this.entity.getEquipment().setHelmet(getCustomSkull(texture));
  }
}
