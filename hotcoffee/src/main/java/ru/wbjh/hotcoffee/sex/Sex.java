package ru.wbjh.hotcoffee.sex;

import org.bukkit.entity.Player;
import ru.melonhell.animatronics.api.AnimatronicsAPI;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.legacy.animations.LegacyAnimationFactory;
import ru.melonhell.animatronics.legacy.animations.PlayerAnimation;

public class Sex {

//    static FileConfiguration config = configManager.get(null, "config");
    static CameraManager cameraManager = AnimatronicsAPI.getService(CameraManager.class);
    static LegacyAnimationFactory legacyAnimationFactory = AnimatronicsAPI.getService(LegacyAnimationFactory.class);

    public static void sex(Player player_from, Player player_to, String sex_pose, boolean is_player_from_male, boolean is_player_to_male, boolean is_player_from_active) {
        if (cameraManager.isLocked(player_from)) return;
        if (cameraManager.isLocked(player_to)) return;

        Player player_active;
        Player player_passive;

        if (is_player_from_active) {
            player_active = player_from;
            player_passive = player_to;
        } else {
            player_active = player_to;
            player_passive = player_from;
        }

        PlayerAnimation pa = legacyAnimationFactory.newPlayerAnimation(sex_pose, player_active.getLocation());
        pa.addPlayer(player_active);
        pa.addPlayer(player_passive);
        pa.play();
    }

    public static void sex_with_bot(Player player, String bot_skin, String sex_pose, boolean is_active, Runnable runnable) {
        if (cameraManager.isLocked(player)) return;
        PlayerAnimation pa = legacyAnimationFactory.newPlayerAnimation(sex_pose, player.getLocation());
        if (is_active) {
            pa.addPlayer(player);
            pa.addBot(bot_skin);
        } else {
            pa.addBot(bot_skin);
            pa.addPlayer(player);
        }
        pa.play();
    }
}
