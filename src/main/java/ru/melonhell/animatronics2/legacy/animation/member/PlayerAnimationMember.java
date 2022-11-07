package ru.melonhell.animatronics2.legacy.animation.member;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import ru.melonhell.animatronics2.legacy.camera.Camera;
import ru.melonhell.animatronics2.legacy.camera.CameraManager;

@RequiredArgsConstructor
public class PlayerAnimationMember implements IHumanAnimationMember {
    @Getter
    private final Player player;
    @Getter
    private final String alternativeSkinName;

    @Getter
    @Setter
    private Runnable onPlayerQuit = () -> {};
    @Getter
    @Setter
    private Runnable onPlayerSneak = () -> {};

    private final CameraManager cameraManager;

    @Override
    public boolean canStart() {
        return !cameraManager.isLocked(player);
    }

    @Override
    public void onStart(Location location) {
        Camera camera = cameraManager.lock(player, location);
        camera.setRunOnShift(onPlayerSneak);
        camera.setRunOnQuit(onPlayerQuit);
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
