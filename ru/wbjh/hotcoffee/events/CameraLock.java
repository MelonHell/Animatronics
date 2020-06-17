package ru.wbjh.hotcoffee.events;

import java.util.logging.Logger;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.metadata.Metadatable;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ru.wbjh.hotcoffee.Main;
import ru.wbjh.hotcoffee.funcs.MetadataManager;
import ru.wbjh.hotcoffee.funcs.PolarRotate;

public class CameraLock implements Listener {
  static Main plugin = (Main)Main.getPlugin(Main.class);
  
  @EventHandler
  public void lockCameraEvent(PlayerMoveEvent e) {
    lockCameraEventFunc(e.getPlayer(), e.getTo());
  }
  
  public static void lockCameraEventFunc(Player p, Location loc) {
    if (MetadataManager.has((Metadatable)p, "camera_lock")) {
      ArmorStand stand;
      Location center = (Location)MetadataManager.get((Metadatable)p, "camera_lock");
      World world = p.getWorld();
      Location standLoc = (new Location(world, 0.0D, -1.62D, 0.0D)).add(center);
      standLoc.setPitch(-loc.getPitch());
      standLoc.setYaw(loc.getYaw() + 180.0F);
      p.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 10, 0, false, false, false));
      if (MetadataManager.has((Metadatable)p, "camera_lock_stand")) {
        stand = (ArmorStand)MetadataManager.get((Metadatable)p, "camera_lock_stand");
      } else {
        Logger.getLogger("HotCoffee").info("------------------- new stand");
        stand = (ArmorStand)world.spawn(standLoc, ArmorStand.class);
        stand.setGravity(false);
        stand.setVisible(false);
        MetadataManager.set((Metadatable)p, "camera_lock_stand", stand);
      } 
      stand.teleport(standLoc);
      Block block = stand.getTargetBlock(null, 6);
      Location block_loc = new Location(world, block.getX() + 0.5D, block.getY() + 0.5D, block.getZ() + 0.5D);
      double radius = (center.distance(block_loc) - 1.25D > 4.0D) ? 4.0D : (center.distance(block_loc) - 1.25D);
      Location newLoc = PolarRotate.polar_rotate_3d_yaw_pitch(center, loc.getYaw(), loc.getPitch(), radius).add(0.0D, -1.62D, 0.0D);
      newLoc.setYaw(loc.getYaw());
      newLoc.setPitch(loc.getPitch());
      p.teleport(newLoc);
    } 
  }
  
  public static void lockCamera(Player p, Location center) {
    for (Player other : plugin.getServer().getOnlinePlayers()) {
      if (other.getName() != p.getName())
        other.hidePlayer((Plugin)plugin, p); 
    } 
    MetadataManager.set((Metadatable)p, "camera_lock", center);
    lockCameraEventFunc(p, p.getLocation());
  }
  
  public static void unlockCamera(Player p) {
    Location tp_loc = (Location)MetadataManager.get((Metadatable)p, "camera_lock");
    MetadataManager.remove((Metadatable)p, "camera_lock");
    if (MetadataManager.has((Metadatable)p, "camera_lock_stand")) {
      ArmorStand stand = (ArmorStand)MetadataManager.get((Metadatable)p, "camera_lock_stand");
      stand.remove();
      MetadataManager.remove((Metadatable)p, "camera_lock_stand");
    } 
    for (Player other : plugin.getServer().getOnlinePlayers()) {
      if (other.getName() != p.getName())
        try {
          other.showPlayer((Plugin)plugin, p);
        } catch (IllegalStateException illegalStateException) {} 
    } 
    Bukkit.getScheduler().runTask((Plugin)plugin, () -> p.teleport(tp_loc));
  }
}
