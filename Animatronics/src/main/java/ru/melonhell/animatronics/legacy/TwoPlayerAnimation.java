package ru.melonhell.animatronics.legacy;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.member.BotAnimationMember;
import ru.melonhell.animatronics.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.animation.AnimationFactory;
import ru.melonhell.animatronics.animation.AnimationBuilder;
import ru.melonhell.animatronics.data.folder.AnimationDataGetter;

@Deprecated
@Component
@RequiredArgsConstructor
public class TwoPlayerAnimation {

    private final CameraManager cameraManager;
    private final AnimationFactory animationFactory;
    private final AnimationDataGetter animationDataGetter;

    public void play(Player player1, Player player2, Location location, String animName) {
        if (cameraManager.isLocked(player1)) return;
        if (cameraManager.isLocked(player2)) return;

        AnimationBuilder animationBuilder = animationFactory.newAnimationBuilder();
        animationBuilder.setAnimationData(animationDataGetter.getAnimationData(animName));
        animationBuilder.setLocation(location);
        animationBuilder.addMember(new PlayerAnimationMember(player1, "steve", cameraManager));
        animationBuilder.addMember(new PlayerAnimationMember(player2, "steve", cameraManager));
        animationBuilder.create().play();
    }

    public void play(Player player, String botSkin, String animName, boolean isActive) {
        if (cameraManager.isLocked(player)) return;
        AnimationBuilder animationBuilder = animationFactory.newAnimationBuilder();
        animationBuilder.setAnimationData(animationDataGetter.getAnimationData(animName));
        animationBuilder.setLocation(player.getLocation());
        if (isActive) {
            animationBuilder.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
            animationBuilder.addMember(new BotAnimationMember(botSkin));
        } else {
            animationBuilder.addMember(new BotAnimationMember(botSkin));
            animationBuilder.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
        }
        animationBuilder.create().play();
    }
}
