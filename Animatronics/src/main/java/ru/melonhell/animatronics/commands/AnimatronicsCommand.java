package ru.melonhell.animatronics.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.PaperCommandManager;
import co.aikar.commands.annotation.*;
import co.aikar.commands.bukkit.contexts.OnlinePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.member.BotAnimationMember;
import ru.melonhell.animatronics.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.data.config.RequestMessagesConfig;
import ru.melonhell.animatronics.animation.AnimationFactory;
import ru.melonhell.animatronics.animation.AnimationBuilder;
import ru.melonhell.animatronics.data.folder.AnimationDataGetter;
import ru.melonhell.animatronics.legacy.CooldownUtils;
import ru.melonhell.animatronics.models.player.TestPart;
import ru.melonhell.animatronics.requests.AnimationRequestSender;
import ru.melonhell.animatronics.skins.SkinGenerator;
import ru.melonhell.melonpacketlib.PacketEntityService;
import ru.melonhell.melonpacketlib.playerGroup.buildIn.AllPlayersGroup;

import javax.annotation.PostConstruct;

@Component
@RequiredArgsConstructor
@CommandAlias("animatronics")
public class AnimatronicsCommand extends BaseCommand {

    private final PaperCommandManager paperCommandManager;
    private final CameraManager cameraManager;
    private final CooldownUtils cooldownUtils;
    private final SkinGenerator skinGenerator;
    private final AnimationFactory animationFactory;
    private final RequestMessagesConfig requestMessagesConfig;
    private final AnimationRequestSender animationRequestSender;
    private final AnimationDataGetter animationDataGetter;
    private final PacketEntityService packetEntityService;

    @PostConstruct
    private void init() {
        paperCommandManager.registerCommand(this);
    }

    @Default
    public void help(CommandSender sender) {
        sender.sendMessage("Бля чел ты тупой?");
    }

    @Subcommand("test")
    @CommandPermission("op")
    public void test(Player player) {
//        new TestPart(packetEntityService.createGroup(player.getLocation(), AllPlayersGroup.INSTANCE), 3, 3, 3, player.getLocation(), new Vector());
    }

    @Subcommand("playanim")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> <pose> [bot]")
    @CommandCompletion("@players @animation @boolean")
    public void playAnim(CommandSender sender, OnlinePlayer onlinePlayer, String anim, @Default("false") boolean bot) {
        Player player = onlinePlayer.getPlayer();
        if (cameraManager.isLocked(player)) return;
        if (cooldownUtils.cooldown(player, "animation", 30)) return;
        AnimationBuilder animationBuilder = animationFactory.newAnimationBuilder();
        animationBuilder.setAnimationData(animationDataGetter.getAnimationData(anim));
        animationBuilder.setLocation(player.getLocation());
        animationBuilder.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
        if (bot) animationBuilder.addMember(new BotAnimationMember("steve"));
        animationBuilder.create().play();
    }

    @Subcommand("generateskin")
    @CommandPermission("animatronics.generateskin")
    @Syntax("<name> <url>")
    public void generateSkin(CommandSender sender, String name, String url) {
        skinGenerator.generateSkinFromUrl(url, name, () -> sender.sendMessage("skin " + name + " generated"));
    }

    @Subcommand("sendrequest")
    @CommandPermission("animatronics.sendrequest")
    @Syntax("<name> <url>")
    @CommandCompletion("@players @players @animation @request_message")
    public void sendRequest(CommandSender sender, OnlinePlayer playerFrom, OnlinePlayer playerTo, String animName, String requestMessagesName) {
        if (cooldownUtils.cooldown(playerFrom.getPlayer(), "animation", 30)) return;
        animationRequestSender.send(playerFrom.getPlayer(), playerTo.getPlayer(), animName, requestMessagesConfig.getRequestMessagesMap().get(requestMessagesName));
    }

    @Subcommand("reload")
    @CommandPermission("animatronics.reload")
    public void reload(CommandSender sender) {
        animationDataGetter.reload();
        sender.sendMessage("[Animatronics] success");
    }
}
