package ru.melonhell.playerdummies.legacy;

import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import ru.melonhell.playerdummies.PlayerDummies;
import ru.melonhell.playerdummies.dummy.Dummy;

import java.util.List;

@Deprecated
public class LegacyAnimations {

    static PlayerDummies plugin = PlayerDummies.getPlugin(PlayerDummies.class);

    public static void runAnimation(FileConfiguration fileConfiguration, int id, Dummy dummy, double rot, int repeats, Runnable callback) {

        new Thread(() -> {
            try {
                Location location = dummy.getLocation();
                List<Integer> poseIdsList = fileConfiguration.getIntegerList("animations." + id + ".poses");
                List<Integer> delaysList = fileConfiguration.getIntegerList("animations." + id + ".delays");
                int posesCount = poseIdsList.size();
                LegacyPose[] legacyPose = new LegacyPose[posesCount + 1];
                for (int i = 0; i < posesCount; i++) {
                    legacyPose[i] = new LegacyPose(fileConfiguration, poseIdsList.get(i));
                }
                legacyPose[posesCount] = new LegacyPose(fileConfiguration, poseIdsList.get(0));
                Thread.sleep(1000);
                int fps = 10;
                for (int i = 0; i < repeats; i++) {
                    for (int j = 0; j < posesCount; j++) {
                        int delay = delaysList.get(j);
                        int frames = (int) Math.round(fps * delay / 1000.0);
                        for (int k = 0; k < frames; k++) {
                            for (Player p : plugin.getServer().getOnlinePlayers()) {
                                try {
                                    if (j == 0 & k == 2)
                                        p.playSound(location, Sound.valueOf("ENTITY_SLIME_HURT_SMALL"), 0.2f, 0.8f);
                                    if (j == 1 & k == 2)
                                        p.playSound(location, Sound.valueOf("ENTITY_SALMON_HURT"), 0.2f, 0.8f);
                                } catch (Exception ignored) {
                                    try {
                                        if (j == 0)
                                            p.playSound(location, Sound.valueOf("ENTITY_SMALL_SLIME_HURT"), 0.2f, 0.8f);
                                        if (j == 1) p.playSound(location, Sound.valueOf("BLOCK_SLIME_HIT"), 0.2f, 0.8f);
                                    } catch (Exception ignored1) {
                                    }
                                }
                            }
                            //dummy.loadLegacyPose(new LegacyPose(legacyPose[j], legacyPose[j+1], (k / (double)frames)), location, rot);
                            new LegacyPose(legacyPose[j], legacyPose[j + 1], (k / (double) frames)).load(dummy, location, rot);
                            Thread.sleep(delay / frames);
                        }
                    }
                }
                callback.run();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
