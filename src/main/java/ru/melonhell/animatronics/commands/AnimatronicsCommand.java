package ru.melonhell.animatronics.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.PaperCommandManager;
import co.aikar.commands.annotation.*;
import com.google.common.collect.ImmutableList;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.reader.AnimationReaderFactory;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.legacy.animations.PlayerAnimation;
import ru.melonhell.animatronics.legacy.utils.CooldownUtils;
import ru.melonhell.animatronics.legacy.wbjhlib.ConfigManager;
import ru.melonhell.animatronics.skins.SkinGenerator;
import ru.melonhell.animatronics.skins.SkinLoader;
import ru.spliterash.splib.packetStand.domain.PacketStandService;
import ru.spliterash.springspigot.schedule.ScheduleService;

import javax.annotation.PostConstruct;

@Component
@RequiredArgsConstructor
@CommandAlias("animatronics")
public class AnimatronicsCommand extends BaseCommand {

    private final SkinLoader skinLoader;
    private final CameraManager cameraManager;
    private final ConfigManager configManager;
    private final ScheduleService scheduleService;
    private final CooldownUtils cooldownUtils;
    private final SkinGenerator skinGenerator;
    private final AnimationReaderFactory animationReaderFactory;
    private final JavaPlugin javaPlugin;
    private final PaperCommandManager paperCommandManager;
    private final PacketStandService packetStandService;

    @PostConstruct
    private void init() {
        paperCommandManager.registerCommand(this);
        paperCommandManager.getCommandCompletions().registerCompletion("animation", context -> configManager.getFolders("animations"));
        paperCommandManager.getCommandCompletions().registerCompletion("boolean", context -> ImmutableList.of("true", "false"));
    }

    @Default
    public void help(CommandSender sender) {
        sender.sendMessage("Бля чел ты тупой?");
    }

    @Subcommand("playanim")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> <pose> <enable bot>")
    @CommandCompletion("@players @animation @boolean")
    public void playAnim(CommandSender sender, String playerName, String anim, @Default("false") boolean bot) {
        Player player = Bukkit.getPlayer(playerName);
        if (player == null) return;
        if (cameraManager.isLocked(player)) return;
        if (cooldownUtils.cooldown(player, "animation", 30)) return;
        PlayerAnimation animation = new PlayerAnimation(anim, skinLoader, cameraManager, configManager, scheduleService, player.getLocation(), animationReaderFactory, javaPlugin, packetStandService);
        animation.addPlayer(player);
        if (bot) animation.addBot("steve");
        animation.play();
    }

    @Subcommand("generateskin")
    @CommandPermission("animatronics.generateskin")
    @Syntax("<name> <url>")
    public void generateSkin(CommandSender sender, String name, String url) {
        skinGenerator.generateSkinFromUrl(url, name, () -> sender.sendMessage("skin " + name + " generated"));
    }
}
