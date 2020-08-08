package ru.wbjh.playerdummies.objects.dummy;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.lang.reflect.Method;
import java.util.UUID;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.apache.commons.math3.geometry.euclidean.threed.RotationConvention;
import org.apache.commons.math3.geometry.euclidean.threed.RotationOrder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitScheduler;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.funcs.Cleaner;
import ru.wbjh.playerdummies.funcs.NBT;
import ru.wbjh.playerdummies.funcs.PolarRotate;
import ru.wbjh.playerdummies.objects.StandPos;

public class MiniSkull {
  ArmorStand armorStandActive;
  
  ArmorStand armorStandInactive;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  String texture;
  
  ItemStack customSkull;
  
  Main plugin = (Main)Main.getPlugin(Main.class);
  
  BukkitScheduler scheduler = Bukkit.getServer().getScheduler();
  
  public MiniSkull(Location loc, EulerAngle angle) {
    this.armorStandActive = summon(loc, angle);
    this.armorStandInactive = summon(loc, angle);
  }
  
  public ArmorStand summon(Location loc, EulerAngle angle) {
    StandPos standPos = generate_pos(loc, angle);
    ArmorStand newArmorStand = (ArmorStand)loc.getWorld().spawn(standPos.loc, ArmorStand.class, stand -> {
          stand.setSilent(true);
          stand.setVisible(false);
        });
    newArmorStand.setRightArmPose(standPos.angle);
    Cleaner.addUUID(newArmorStand);
    newArmorStand.setCustomName("WBJH-DummyPart");
    newArmorStand.setGravity(false);
    newArmorStand.setArms(true);
    NBT.armorStandBlockAllSlots(newArmorStand);
    return newArmorStand;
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
    this.customSkull = head;
    return head;
  }
  
  public void remove() {
    Cleaner.removeUUID(this.armorStandActive);
    Cleaner.removeUUID(this.armorStandInactive);
    this.scheduler.scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
          this.armorStandActive.remove();
          this.armorStandInactive.remove();
        }2L);
  }
  
  public StandPos generate_pos(Location loc, EulerAngle angle) {
    double def_arm_pos_x = -0.5125D;
    double def_arm_pos_y = 0.345D;
    double def_arm_pos_z = 0.425D;
    double arm_pos_x = def_arm_pos_x;
    double arm_pos_y = def_arm_pos_y;
    double arm_pos_z = def_arm_pos_z;
    Rotation rot = new Rotation(RotationOrder.XZY, RotationConvention.VECTOR_OPERATOR, angle.getX() + 1.0E-4D, -angle.getZ() + 1.0E-4D, angle.getY() + 1.0E-4D);
    double[] angles = rot.getAngles(RotationOrder.YZY, RotationConvention.VECTOR_OPERATOR);
    double arm_rot_z = angles[1];
    double arm_rot_s = angles[2];
    double arm_rot_y = angles[0];
    double[] result_rotate_y = PolarRotate.polar_rotate_2d(arm_pos_x, arm_pos_z, arm_rot_y);
    arm_pos_x = result_rotate_y[0];
    arm_pos_z = result_rotate_y[1];
    double[] result_rotate_z = PolarRotate.polar_rotate_2d(arm_pos_x, arm_pos_y, arm_rot_z);
    arm_pos_x = result_rotate_z[0];
    arm_pos_y = result_rotate_z[1];
    double stand_pos_x = arm_pos_x - def_arm_pos_x - 0.20000000298023224D;
    double stand_pos_y = arm_pos_y - def_arm_pos_y - 1.0299999713897705D;
    double stand_pos_z = arm_pos_z - def_arm_pos_z + 0.42500001192092896D;
    double[] result_rotate_s = PolarRotate.polar_rotate_2d(stand_pos_x, stand_pos_z, arm_rot_s);
    stand_pos_x = result_rotate_s[0];
    stand_pos_z = result_rotate_s[1];
    double stand_rot_x = Math.toRadians(315.0D);
    double stand_rot_y = Math.toRadians(225.0D) + arm_rot_y;
    double stand_rot_z = -arm_rot_z;
    double stand_rot_s = arm_rot_s;
    this.location = loc;
    this.eulerAngle = angle;
    Location teleport = (new Location(loc.getWorld(), stand_pos_x, stand_pos_y, stand_pos_z)).add(loc);
    teleport.setYaw((float)Math.toDegrees(stand_rot_s));
    EulerAngle armPose = new EulerAngle(stand_rot_x, stand_rot_y, stand_rot_z);
    return new StandPos(teleport, armPose);
  }
  
  public void move(Location loc, EulerAngle angle) {
    StandPos standPos = generate_pos(loc, angle);
    this.scheduler.scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
          this.armorStandActive.teleport(standPos.loc);
          this.armorStandActive.setRightArmPose(standPos.angle);
        }0L);
    this.scheduler.scheduleSyncDelayedTask((Plugin)this.plugin, () -> this.armorStandActive.getEquipment().setItemInMainHand(this.customSkull), 2L);
    this.scheduler.scheduleSyncDelayedTask((Plugin)this.plugin, () -> {
          Location tp2loc = new Location(loc.getWorld(), 25000.0D, 1.0D, 25000.0D);
          tp2loc.setYaw(standPos.loc.getYaw());
          this.armorStandInactive.teleport(tp2loc);
          this.armorStandInactive.getEquipment().setItemInMainHand(new ItemStack(Material.AIR));
          ArmorStand temp = this.armorStandActive;
          this.armorStandActive = this.armorStandInactive;
          this.armorStandInactive = temp;
        }3L);
  }
  
  public void setTexture(String texture) {
    this.texture = texture;
    getCustomSkull(texture);
  }
}
