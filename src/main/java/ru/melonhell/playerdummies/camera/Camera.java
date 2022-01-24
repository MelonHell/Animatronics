package ru.melonhell.playerdummies.camera;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import ru.melonhell.packetstandlib.armorstands.SingleArmorStand;
import ru.melonhell.packetstandlib.data.ArmorStandMetadata;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.funcs.MathShit;
import ru.melonhell.playerdummies.funcs.RayTrace;

@Getter
@RequiredArgsConstructor
public class Camera {

    private final Player player;
    private final Location centerLocation;
    private final Location backLocation;
    private final Plugin plugin;
    private final Hider hider;

    @Setter
    private boolean stopOnShift = false;
    @Setter
    private Runnable runOnShift = () -> {
    };
    private boolean isActive = false;
    private Model chairEntityModel;
    private SingleArmorStand chairEntity;
    int taskId;
    @Setter
    double maxRadius = 5;


    public void addEffects() {
        player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 20, 0, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.DAMAGE_RESISTANCE, 20, 10, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 20, 10, false, false));
        player.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, 20, 10, false, false));
    }

    public void lockCameraEventFunc() {
        Location center = centerLocation.clone();
        Double radius = RayTrace.worldRayTraceBlocks(center, player.getLocation().getDirection().multiply(-1), maxRadius);
        if (radius == null) radius = this.maxRadius;
        Location newLoc = MathShit.getCameraLoc(center, player.getLocation().getYaw(), player.getLocation().getPitch(), radius - 1).add(0, -1.5, 0);
        chairEntity.setPassengers(new Player[]{player});
        chairEntity.teleport(newLoc);
        addEffects();
    }

    public void run() {
        if (isActive) return;
        isActive = true;
        ArmorStandMetadata meta = new ArmorStandMetadata();
        meta.setSmall(true);
        meta.setInvisible(true);
        chairEntityModel = new Model();
        chairEntity = new SingleArmorStand(chairEntityModel, centerLocation, meta);
        taskId = Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, this::lockCameraEventFunc, 0, 2);
        hider.hide(player);
    }

    public void stop() {
        if (!isActive) return;
        isActive = false;
        Bukkit.getScheduler().cancelTask(taskId);
        chairEntityModel.remove();
        hider.show(player);
        Bukkit.getScheduler().runTask(plugin, () -> player.teleport(backLocation));
        player.removePotionEffect(PotionEffectType.INVISIBILITY);
    }
}
