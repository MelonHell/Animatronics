package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.lang.reflect.Method;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.EnumItemSlot;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.objects.dummy.PacketArmorStand;

public class Head {
  PacketArmorStand entity;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  public Head(Location loc, EulerAngle angle) {
    this.location = loc;
    this.eulerAngle = angle;
    Location spawn_pos = (new Location(loc.getWorld(), 0.0D, -1.5D, 0.0D)).add(loc);
    this.entity = new PacketArmorStand(spawn_pos);
    this.entity.setHeadPose(angle);
  }
  
  public void move(Location loc, EulerAngle angle) {
    this.location = loc;
    this.eulerAngle = angle;
    Location spawnLoc = (new Location(loc.getWorld(), 0.0D, -1.5D, 0.0D, (float)Math.toDegrees(angle.getY()), 0.0F)).add(loc);
    this.entity.setHeadPose(angle.setY(0.0D));
    this.entity.teleport(spawnLoc);
  }
  
  public void remove() {
    this.entity.remove();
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
    this.entity.setItem(EnumItemSlot.HEAD, getCustomSkull(texture));
  }
}
