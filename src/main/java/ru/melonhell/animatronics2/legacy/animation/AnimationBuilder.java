package ru.melonhell.animatronics2.legacy.animation;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.animation.member.IAnimationMember;
import ru.melonhell.animatronics2.legacy.animation.member.IHumanAnimationMember;
import ru.melonhell.animatronics2.legacy.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics2.legacy.data.config.animation.IAnimationData;
import ru.melonhell.animatronics2.legacy.models.Model;
import ru.melonhell.animatronics2.legacy.models.player.PlayerModel;
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory;
import ru.melonhell.animatronics2.legacy.skins.SkinLoader;
import ru.melonhell.animatronics2.legacy.utils.RayTrace;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class AnimationBuilder {

    private IAnimationData animationData = null;
    private Location location = null;
    private Integer duration = null;

    private final SkinLoader skinLoader;
    private final ModelStandFactory modelStandFactory;
    private final AnimationFactory animationFactory;
    private final List<IAnimationMember> members = new ArrayList<>();

    public void addMember(IAnimationMember member) {
        members.add(member);
    }

    public AnimationPlayer build() {

        if (animationData == null) throw new RuntimeException("animationData null");
        if (location == null) throw new RuntimeException("location null");

        Location newLocation = location.clone();
        Double radius = RayTrace.worldRayTraceBlocks(location, new Vector(0, -1, 0), 32, 0);
        if (radius != null) {
            newLocation = RayTrace.getPosition(location, new Vector(0, -1, 0), radius);
            newLocation.setYaw(location.getYaw());
            newLocation.setPitch(location.getPitch());
        }
        List<Model> models = new ArrayList<>();
        for (IAnimationMember member : members) {
            if (member instanceof IHumanAnimationMember) {
                PlayerModel playerModel = new PlayerModel(modelStandFactory, newLocation);
                skinLoader.loadSkin(playerModel, (IHumanAnimationMember) member);
                models.add(playerModel);
            } else {
                throw new RuntimeException("Этот мембер ещё не реализован");
            }
        }
        AnimationPlayer animationPlayer = animationFactory.newAnimationPlayer(animationData, models, newLocation);
        for (IAnimationMember member : members) {
            if (member instanceof PlayerAnimationMember) {
                PlayerAnimationMember playerAnimationMember = (PlayerAnimationMember) member;
                playerAnimationMember.setOnPlayerSneak(animationPlayer::stop);
                playerAnimationMember.setOnPlayerQuit(animationPlayer::stop);
            }
            member.onStart(newLocation.clone().add(0, 1.5, 0));
        }
        animationPlayer.setCallback(() -> {
            members.forEach(IAnimationMember::onStop);
            models.forEach(Model::remove);
        });
        animationPlayer.setCustomDuration(duration);
        return animationPlayer;
    }
}
