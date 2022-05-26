package ru.melonhell.animatronics.animation.member;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import ru.melonhell.animatronics.camera.CameraManager;

@RequiredArgsConstructor
public class PlayerAnimationMember implements IHumanAnimationMember {
    @Getter
    private final Player player;
    @Getter
    private final String alternativeSkinName;

    private final CameraManager cameraManager;

    @Override
    public boolean canStart() {
        return !cameraManager.isLocked(player);
    }

    @Override
    public void onStart(Location location) {
        cameraManager.lock(player, location);
    }

    @Override
    public void onStop() {
        cameraManager.unlock(player);
    }

    @Override
    public String getName() {
        return player.getName();
    }
}
