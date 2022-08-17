package ru.melonhell.animatronics.camera;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ru.melonhell.animatronics.math.MathShit;
import ru.melonhell.animatronics.utils.RayTrace;
import ru.melonhell.melonpacketlib.PacketEntityGroup;
import ru.melonhell.melonpacketlib.entities.PacketEntity;
import ru.melonhell.melonpacketlib.objects.metadata.ArmorStandMetadata;

import java.util.Collections;

@Getter
@RequiredArgsConstructor
public class Camera {

    private final Player player;
    private final Location centerLocation;
    private final Location backLocation;
    private final Plugin plugin;
    private final Hider hider;
    private final PacketEntityGroup group;

    @Setter
    private Runnable runOnShift = () -> {
    };
    @Setter
    private Runnable runOnQuit = () -> {
    };
    private boolean isActive = false;
    private PacketEntity chairEntity;
    private int taskId;
    @Setter
    private double maxRadius = 5;

    private static Location getCameraLoc(Location location, double yaw, double pitch, double radius) {
        double x = Math.sin(Math.toRadians(yaw)) * radius * Math.cos(Math.toRadians(pitch)) + location.getX();
        double z = Math.cos(Math.toRadians(yaw)) * -radius * Math.cos(Math.toRadians(pitch)) + location.getZ();
        double y = Math.sin(Math.toRadians(pitch)) * radius + location.getY();
        return new Location(location.getWorld(), x, y, z);
    }

    public void addEffects() {
        player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 20, 0, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 20, 10, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 20, 10, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, 20, 10, false, false));
    }

    public void lockCameraEventFunc() {
        Location center = centerLocation.clone();
        Double radius = RayTrace.worldRayTraceBlocks(center, player.getLocation().getDirection().multiply(-1), maxRadius, 1);
        if (radius == null) radius = this.maxRadius;
        Location newLoc = getCameraLoc(center, player.getLocation().getYaw(), player.getLocation().getPitch(), radius - 1).add(0, -1.5, 0);
        chairEntity.setPassengers(Collections.singleton(player.getEntityId()));
        chairEntity.teleport(newLoc);
        addEffects();
    }

    public void run() {
        if (isActive) return;
        isActive = true;
        chairEntity = group.createEntity(centerLocation, EntityType.ARMOR_STAND);
        ArmorStandMetadata metadata = (ArmorStandMetadata) chairEntity.getMetadata();
        metadata.setSmall(true);
        metadata.setInvisible(true);
        metadata.setMarker(true);
        metadata.setNoBasePlate(true);
        chairEntity.setMetadata(metadata);
        chairEntity.spawn();
        taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, this::lockCameraEventFunc, 0, 2);
        hider.hide(player);
    }

    public void stop() {
        if (!isActive) return;
        isActive = false;
        Bukkit.getScheduler().cancelTask(taskId);
        chairEntity.delete();
        hider.show(player);
        Bukkit.getScheduler().runTask(plugin, () -> player.teleport(backLocation));
        player.removePotionEffect(PotionEffectType.INVISIBILITY);
    }
}
