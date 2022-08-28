package ru.melonhell.animatronics.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.PaperCommandManager;
import co.aikar.commands.annotation.*;
import co.aikar.commands.bukkit.contexts.OnlinePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.AnimationFactory;
import ru.melonhell.animatronics.animation.AnimationBuilder;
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

    private final Map<CommandSender, AnimationBuilder> map = new HashMap<>();

    @PostConstruct
    private void init() {
        paperCommandManager.registerCommand(this);
    }

    @Subcommand("new")
    @CommandPermission("animatronics.playanim")
    @Syntax("<pose>")
    @CommandCompletion("@animation")
    public void newAnimation(CommandSender sender, String anim) {
        AnimationBuilder animationBuilder = animationFactory.newAnimationBuilder();
        animationBuilder.setAnimationData(animationDataGetter.getAnimationData(anim));
        map.put(sender, animationBuilder);
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("add_player")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> [setLocation] [altSkin]")
    @CommandCompletion("@players @boolean steve")
    public void addPlayer(CommandSender sender, OnlinePlayer player, @Default("false") boolean setLocation, @Default("steve") String altSkin) {
        sender.sendMessage("setLocation " + setLocation);
        AnimationBuilder animationBuilder = map.get(sender);
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animationBuilder.addMember(new PlayerAnimationMember(player.getPlayer(), altSkin, cameraManager));
        if (setLocation) animationBuilder.setLocation(player.getPlayer().getLocation());
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("add_bot")
    @CommandPermission("animatronics.playanim")
    @Syntax("[skin]")
    public void addBot(CommandSender sender, @Default("steve") String skin) {
        AnimationBuilder animationBuilder = map.get(sender);
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animationBuilder.addMember(new BotAnimationMember(skin));
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("set_duration")
    @CommandPermission("animatronics.playanim")
    @Syntax("<duration>")
    public void setDuration(CommandSender sender, int duration) {
        AnimationBuilder animationBuilder = map.get(sender);
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animationBuilder.setDuration(duration);
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("set_location")
    @CommandPermission("animatronics.playanim")
    @Syntax("<world> <x> <y> <z>")
    @CommandCompletion("@worlds")
    public void setLocation(CommandSender sender, String world, double x, double y, double z) {
        AnimationBuilder animationBuilder = map.get(sender);
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        animationBuilder.setLocation(new Location(Bukkit.getWorld(world), x, y, z));
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("set_location_by_player")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player>")
    @CommandCompletion("@players @boolean")
    public void setLocationByPlayer(CommandSender sender, OnlinePlayer player, @Default("false") boolean blockCenter) {
        AnimationBuilder animationBuilder = map.get(sender);
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        Location location = player.getPlayer().getLocation();
        if (blockCenter) {
            location.setX(location.getBlockX() + 0.5);
            location.setZ(location.getBlockZ() + 0.5);
        }
        animationBuilder.setLocation(location);
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("play")
    @CommandPermission("animatronics.playanim")
    public void playAnimation(CommandSender sender) {
        AnimationBuilder animationBuilder = map.get(sender);
        if (animationBuilder == null) {
            sender.sendMessage("крч сначала создай анимку");
            return;
        }
        for (IAnimationMember member : animationBuilder.getMembers()) {
            if (!member.canStart()) {
                sender.sendMessage(member.getName() + " не может учавствовать в анимации");
                return;
            }
        }
        animationBuilder.create().play();
        map.remove(sender);
        sender.sendMessage("[Animatronics] success");
    }

    @Subcommand("play_with_cooldown")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> [altSkin]")
    @CommandCompletion("@players")
    public void playAnimationCd(CommandSender sender, OnlinePlayer player) {
        if (cooldownUtils.cooldown(player.getPlayer(), "animation", 30)) {
            sender.sendMessage(player.getPlayer().getName() + "ждёт кулдаун");
            return;
        }
        playAnimation(sender);
    }
}
