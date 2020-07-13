package ru.wbjh.playerdummies.objects.dummy;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import java.lang.reflect.Method;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.funcs.Cleaner;
import ru.wbjh.playerdummies.funcs.NBT;
import ru.wbjh.playerdummies.funcs.PolarRotate;
import ru.wbjh.playerdummies.objects.StandPos;

public class MiniSkull {
  ArmorStand armorStand;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  String texture;
  
  ItemStack customSkull;
  
  public MiniSkull(Location loc, EulerAngle angle) {
    summon(loc, angle);
  }
  
  private void summon(Location loc, EulerAngle angle) {
    World world = loc.getWorld();
    StandPos standPos = generate_pos(loc, angle);
    this.armorStand = (ArmorStand)world.spawn(standPos.loc, ArmorStand.class, stand -> {
          stand.setSilent(true);
          stand.setVisible(false);
          stand.setRotation(standPos.rot, 0.0F);
        });
    Cleaner.addUUID(this.armorStand);
    this.armorStand.setCustomName("WBJH-DummyPart");
    this.armorStand.setRightArmPose(standPos.angle);
    this.armorStand.setGravity(false);
    this.armorStand.setBasePlate(false);
    this.armorStand.setArms(true);
    this.armorStand.getEquipment().setItemInMainHand(new ItemStack(Material.PLAYER_HEAD));
    NBT.armorStandBlockAllSlots(this.armorStand);
  }
  
  public void hide(boolean isHidden) {
    if (isHidden) {
      this.armorStand.getEquipment().setItemInMainHand(new ItemStack(Material.AIR));
    } else {
      this.armorStand.getEquipment().setItemInMainHand(this.customSkull);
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
    this.customSkull = head;
    return head;
  }
  
  public void remove() {
    Cleaner.removeUUID(this.armorStand);
    this.armorStand.remove();
  }
  
  public static StandPos generate_pos(Location loc, EulerAngle angle) {
    double def_arm_pos_x = -0.5125D;
    double def_arm_pos_y = 0.345D;
    double def_arm_pos_z = 0.425D;
    double arm_pos_x = def_arm_pos_x;
    double arm_pos_y = def_arm_pos_y;
    double arm_pos_z = def_arm_pos_z;
    double arm_rot_z = angle.getX();
    double arm_rot_s = angle.getY() - Math.toRadians(90.0D);
    double arm_rot_y = Math.toRadians(90.0D);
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
    Location teleport = (new Location(loc.getWorld(), stand_pos_x, stand_pos_y, stand_pos_z)).add(loc);
    EulerAngle armPose = new EulerAngle(stand_rot_x, stand_rot_y, stand_rot_z);
    return new StandPos(teleport, armPose, (float)Math.toDegrees(stand_rot_s));
  }
  
  private StandPos generate_rot(EulerAngle angle) {
    double arm_rot_z = angle.getX();
    double arm_rot_s = angle.getY() - Math.toRadians(90.0D);
    double arm_rot_y = Math.toRadians(90.0D);
    double stand_rot_x = Math.toRadians(315.0D);
    double stand_rot_y = Math.toRadians(225.0D) + arm_rot_y;
    double stand_rot_z = -arm_rot_z;
    double stand_rot_s = arm_rot_s;
    EulerAngle armPose = new EulerAngle(stand_rot_x, stand_rot_y, stand_rot_z);
    return new StandPos(armPose, (float)Math.toDegrees(stand_rot_s));
  }
  
  public void move(Location loc, EulerAngle angle) {
    if (angle == this.eulerAngle) {
      this.armorStand.teleport(this.armorStand.getLocation().add(loc.subtract(this.location)));
      return;
    } 
    StandPos standPos = generate_pos(loc, angle);
    this.armorStand.teleport(standPos.loc);
    this.armorStand.setRotation(standPos.rot, 0.0F);
    this.armorStand.setRightArmPose(standPos.angle);
  }
  
  public void move(EulerAngle angle) {
    StandPos standPos = generate_rot(angle);
    this.armorStand.setRightArmPose(standPos.angle);
  }
  
  public void setTexture(String texture) {
    this.texture = texture;
    this.armorStand.getEquipment().setItemInMainHand(getCustomSkull(texture));
  }
}
