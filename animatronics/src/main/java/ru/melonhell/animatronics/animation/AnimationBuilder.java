package ru.melonhell.animatronics.animation;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.animation.member.IAnimationMember;
import ru.melonhell.animatronics.animation.member.IHumanAnimationMember;
import ru.melonhell.animatronics.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics.data.config.animation.IAnimationData;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.melonhell.animatronics.utils.RayTrace;
import ru.spliterash.splib.packetStand.domain.PacketEntityGroup;
import ru.spliterash.splib.packetStand.domain.PacketEntityService;
import ru.spliterash.splib.packetStand.domain.whoSee.AllWhoSee;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
public class AnimationBuilder {

    private IAnimationData animationData = null;
    private Location location = null;
    private Integer duration = null;
    @Setter(AccessLevel.NONE)

    private final SkinLoader skinLoader;
    private final PacketEntityService packetEntityService;
    private final AnimationFactory animationFactory;

    private final List<IAnimationMember> members = new ArrayList<>();

    public void addMember(IAnimationMember member) {
        members.add(member);
    }

    public AnimationPlayer create() {

        if (animationData == null) throw new RuntimeException("animationData null");
        if (location == null) throw new RuntimeException("location null");

        PacketEntityGroup group = packetEntityService.createGroup(location, new AllWhoSee());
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
                PlayerModel playerModel = new PlayerModel(group, newLocation);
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
