package ru.melonhell.animatronics.legacy;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.member.BotAnimationMember;
import ru.melonhell.animatronics.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.animation.AnimationFactory;
import ru.melonhell.animatronics.animation.MemberAnimationCreator;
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

        MemberAnimationCreator pa = animationFactory.newMemberAnimationCreator(animationDataGetter.getAnimationData(animName));
        pa.setLocation(location);
        pa.addMember(new PlayerAnimationMember(player1, "steve", cameraManager));
        pa.addMember(new PlayerAnimationMember(player2, "steve", cameraManager));
        pa.play();
    }

    public void play(Player player, String botSkin, String animName, boolean isActive) {
        if (cameraManager.isLocked(player)) return;
        MemberAnimationCreator pa = animationFactory.newMemberAnimationCreator(animationDataGetter.getAnimationData(animName));
        pa.setLocation(player.getLocation());
        if (isActive) {
            pa.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
            pa.addMember(new BotAnimationMember(botSkin));
        } else {
            pa.addMember(new BotAnimationMember(botSkin));
            pa.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
        }
        pa.play();
    }
}
