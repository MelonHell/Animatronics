package ru.melonhell.animatronics2.legacy.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.PaperCommandManager;
import co.aikar.commands.annotation.*;
import co.aikar.commands.bukkit.contexts.OnlinePlayer;
import lombok.RequiredArgsConstructor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.animation.AnimationBuilder;
import ru.melonhell.animatronics2.legacy.animation.AnimationFactory;
import ru.melonhell.animatronics2.legacy.animation.member.BotAnimationMember;
import ru.melonhell.animatronics2.legacy.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics2.legacy.camera.CameraManager;
import ru.melonhell.animatronics2.legacy.data.config.RequestMessagesConfig;
import ru.melonhell.animatronics2.legacy.data.folder.AnimationDataGetter;
import ru.melonhell.animatronics2.legacy.legacy.CooldownUtils;
import ru.melonhell.animatronics2.legacy.requests.AnimationRequestSender;
import ru.melonhell.animatronics2.legacy.skins.SkinGenerator;

import javax.annotation.PostConstruct;

@Component
@RequiredArgsConstructor
@CommandAlias("animatronics2")
public class AnimatronicsCommand extends BaseCommand {

    private final PaperCommandManager paperCommandManager;
    private final CameraManager cameraManager;
    private final CooldownUtils cooldownUtils;
    private final SkinGenerator skinGenerator;
    private final AnimationFactory animationFactory;
    private final RequestMessagesConfig requestMessagesConfig;
    private final AnimationRequestSender animationRequestSender;
    private final AnimationDataGetter animationDataGetter;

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
    public void playAnim(CommandSender sender, OnlinePlayer onlinePlayer, String anim, @Default("false") boolean bot, @Default("30") int cooldownSeconds) {
        Player player = onlinePlayer.getPlayer();
        if (cameraManager.isLocked(player)) return;
        if (cooldownSeconds != 0 && cooldownUtils.cooldown(player, "animation", cooldownSeconds)) return;
        AnimationBuilder animationBuilder = animationFactory.newAnimationBuilder(anim);
        animationBuilder.setLocation(player.getLocation());
        animationBuilder.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
        if (bot) animationBuilder.addMember(new BotAnimationMember("steve"));
        animationBuilder.build().play();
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
