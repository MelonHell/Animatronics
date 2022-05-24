package ru.melonhell.animatronics.requests;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.api.AnimatronicsAPI;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.legacy.animations.LegacyAnimationFactory;
import ru.melonhell.animatronics.legacy.animations.PlayerAnimation;

@Deprecated
@Component
@RequiredArgsConstructor
public class TwoPlayerAnimation {

    private final CameraManager cameraManager;
    private final LegacyAnimationFactory legacyAnimationFactory;

    public void play(Player player1, Player player2, Location location, String animName) {
        if (cameraManager.isLocked(player1)) return;
        if (cameraManager.isLocked(player2)) return;

        PlayerAnimation pa = legacyAnimationFactory.newPlayerAnimation(animName, location);
        pa.addPlayer(player1);
        pa.addPlayer(player2);
        pa.play();
    }

    public void play(Player player, String botSkin, String animName, boolean isActive) {
        if (cameraManager.isLocked(player)) return;
        PlayerAnimation pa = legacyAnimationFactory.newPlayerAnimation(animName, player.getLocation());
        if (isActive) {
            pa.addPlayer(player);
            pa.addBot(botSkin);
        } else {
            pa.addBot(botSkin);
            pa.addPlayer(player);
        }
        pa.play();
    }
}
