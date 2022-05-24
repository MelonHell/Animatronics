package ru.wbjh.striptizersha;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import ru.melonhell.animatronics.api.AnimatronicsAPI;
import ru.melonhell.animatronics.models.player.PlayerModelFactory;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.skins.SkinLoader;

import java.io.File;
import java.util.Objects;


public class Striptizersha implements Runnable {

    PlayerModel dummy;
    private float r = 0;
    private float h = 0;

    Main plugin = Main.getPlugin(Main.class);

    File file = new File(plugin.getDataFolder() + File.separator, "striptizersha.yml");
    FileConfiguration fc = YamlConfiguration.loadConfiguration(file);

    World world = Bukkit.getWorld(Objects.requireNonNull(fc.getString("striptizersha.location.world")));
    Location loc = new Location(world, fc.getDouble("striptizersha.location.x"), fc.getDouble("striptizersha.location.y"), fc.getDouble("striptizersha.location.z"));

    LegacyPose pose = new LegacyPose(fc, 0);

    Integer taskId;

    Striptizersha() {
        PlayerModelFactory playerModelFactory = AnimatronicsAPI.getService(PlayerModelFactory.class);
        dummy = playerModelFactory.newPlayerModel(loc);
        SkinLoader skinLoader = AnimatronicsAPI.getService(SkinLoader.class);
        skinLoader.loadSkin(dummy, fc.getString("striptizersha.skin"));

        taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(this.plugin, this, 0, fc.getInt("striptizersha.update-ticks"));
    }

    public void remove() {
        dummy.remove();
        Bukkit.getScheduler().cancelTask(taskId);
        Bukkit.getScheduler().cancelTasks(plugin);
    }

    @Override
    public void run() {
        r += 10;
        if (r > 360) r -= 360;
        h = h > 20 ? -20 : h + 1;

        pose.rightArm = pose.rightArm.setX(Math.toRadians(240 + Math.round(60 * Math.abs(h) / 20)));

        Location newLoc = loc.clone().add(0, 0.75 * Math.abs(h) / 20, 0);
        newLoc.setYaw(r + 90);
        pose.load(dummy, newLoc);
    }
}
