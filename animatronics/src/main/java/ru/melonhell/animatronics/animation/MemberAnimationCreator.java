package ru.melonhell.animatronics.animation;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.animation.member.IAnimationMember;
import ru.melonhell.animatronics.animation.member.IHumanAnimationMember;
import ru.melonhell.animatronics.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics.data.config.animation.IAnimationData;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.melonhell.animatronics.utils.RayTrace;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.PacketStandService;
import ru.spliterash.splib.packetStand.domain.whoSee.AllWhoSee;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class MemberAnimationCreator {

    private final IAnimationData animationData;

    private final SkinLoader skinLoader;
    private final PacketStandService packetStandService;
    private final AnimationFactory animationFactory;

    @Getter
    private final List<IAnimationMember> members = new ArrayList<>();

    private Animation animation;

    @Setter
    @Getter
    private Integer duration = null;

    @Getter
    @Setter
    private Location location = null;

    public void addMember(IAnimationMember member) {
        members.add(member);
    }

    public void stop() {
        animation.stop();
    }

    public Animation play() {

        Location location = this.location;

        if (location == null) {
            for (IAnimationMember member : members) {
                if (member instanceof PlayerAnimationMember) {
                    location = ((PlayerAnimationMember) member).getPlayer().getLocation();
                    break;
                }
            }
        }

        if (location == null) throw new RuntimeException("location is null");

        PacketStandGroup group = packetStandService.createGroup(location, new AllWhoSee());
        Location newLocation = location.clone();
        Double radius = RayTrace.worldRayTraceBlocks(location, new Vector(0, -1, 0), 32);
        if (radius != null) {
            newLocation = RayTrace.getPosition(location, new Vector(0, -1, 0), radius);
            newLocation.setYaw(location.getYaw());
            newLocation.setPitch(location.getPitch());
        }
        List<PlayerModel> models = new ArrayList<>();
        for (IAnimationMember member : members) {
            PlayerModel playerModel = new PlayerModel(group, newLocation);
            models.add(playerModel);
            member.onStart(newLocation.clone().add(0, 1.5, 0));
            if (member instanceof IHumanAnimationMember) {
                skinLoader.loadSkin(playerModel, (IHumanAnimationMember) member);
            }
        }
        PlayerModel[] modelsArray = models.toArray(new PlayerModel[0]);
        animation = animationFactory.newAnimation(animationData, modelsArray, newLocation);
        animation.setCallback(() -> {
            for (IAnimationMember member : members) {
                member.onStop();
            }
            for (PlayerModel playerModel : modelsArray) {
                playerModel.remove();
            }
        });
        if (duration == null) animation.play();
        else animation.play(duration);
        return animation;
    }
}
