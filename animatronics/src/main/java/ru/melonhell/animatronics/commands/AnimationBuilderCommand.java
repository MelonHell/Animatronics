package ru.melonhell.animatronics.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.PaperCommandManager;
import co.aikar.commands.annotation.*;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.AnimationFactory;
import ru.melonhell.animatronics.animation.MemberAnimationCreator;
import ru.melonhell.animatronics.animation.member.BotAnimationMember;
import ru.melonhell.animatronics.animation.member.IAnimationMember;
import ru.melonhell.animatronics.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.data.folder.AnimationDataGetter;
import ru.melonhell.animatronics.legacy.CooldownUtils;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Component
@RequiredArgsConstructor
@CommandAlias("animationbuilder")
public class AnimationBuilderCommand extends BaseCommand {
    private final PaperCommandManager paperCommandManager;
    private final AnimationDataGetter animationDataGetter;
    private final AnimationFactory animationFactory;
    private final CameraManager cameraManager;
    private final CooldownUtils cooldownUtils;

    private final Map<CommandSender, MemberAnimationCreator> map = new HashMap<>();

    @PostConstruct
    private void init() {
        paperCommandManager.registerCommand(this);
    }

    @Subcommand("new")
    @CommandPermission("animatronics.playanim")
    @Syntax("<pose>")
    @CommandCompletion("@animation")
    public void newAnimation(CommandSender sender, String anim) {
        MemberAnimationCreator animation = animationFactory.newMemberAnimationCreator(animationDataGetter.getAnimationData(anim));
        map.put(sender, animation);
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("addplayer")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> [altSkin]")
    @CommandCompletion("@players")
    public void addPlayer(CommandSender sender, String playerName, @Default("steve") String altSkin) {
        MemberAnimationCreator animation = map.get(sender);
        if (animation == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animation.addMember(new PlayerAnimationMember(Bukkit.getPlayer(playerName), altSkin, cameraManager));
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("addbot")
    @CommandPermission("animatronics.playanim")
    @Syntax("[skin]")
    public void addBot(CommandSender sender, @Default("steve") String skin) {
        MemberAnimationCreator animation = map.get(sender);
        if (animation == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animation.addMember(new BotAnimationMember(skin));
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("setduration")
    @CommandPermission("animatronics.playanim")
    @Syntax("<duration>")
    public void setDuration(CommandSender sender, int duration) {
        MemberAnimationCreator animation = map.get(sender);
        if (animation == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animation.setDuration(duration);
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("setlocation")
    @CommandPermission("animatronics.playanim")
    @Syntax("<world> <x> <y> <z>")
    @CommandCompletion("@worlds")
    public void setLocation(CommandSender sender, String world, double x, double y, double z) {
        MemberAnimationCreator animation = map.get(sender);
        if (animation == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animation.setLocation(new Location(Bukkit.getWorld(world), x, y, z));
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("play")
    @CommandPermission("animatronics.playanim")
    public void playAnimation(CommandSender sender) {
        MemberAnimationCreator animation = map.get(sender);
        if (animation == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        for (IAnimationMember member : animation.getMembers()) {
            if (!member.canStart()) {
                sender.sendMessage(member.getName() + " не может учавствовать в анимации");
                return;
            }
        }
        animation.play();
        map.remove(sender);
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("playcd")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> [altSkin]")
    @CommandCompletion("@players")
    public void playAnimation(CommandSender sender, String playerName) {
        Player player = Bukkit.getPlayer(playerName);
        if (cooldownUtils.cooldown(player, "animation", 30)) {
            sender.sendMessage(playerName + "ждёт кулдаун");
            return;
        }
        playAnimation(sender);
    }
}
