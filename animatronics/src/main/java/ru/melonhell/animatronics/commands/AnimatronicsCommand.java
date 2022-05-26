package ru.melonhell.animatronics.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.PaperCommandManager;
import co.aikar.commands.annotation.*;
import com.google.common.collect.ImmutableList;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.animation.member.BotAnimationMember;
import ru.melonhell.animatronics.animation.member.PlayerAnimationMember;
import ru.melonhell.animatronics.camera.CameraManager;
import ru.melonhell.animatronics.data.config.RequestMessagesConfig;
import ru.melonhell.animatronics.animation.AnimationFactory;
import ru.melonhell.animatronics.animation.MemberAnimationCreator;
import ru.melonhell.animatronics.data.folder.AnimationDataGetter;
import ru.melonhell.animatronics.legacy.CooldownUtils;
import ru.melonhell.animatronics.requests.AnimationRequestSender;
import ru.melonhell.animatronics.skins.SkinGenerator;

import javax.annotation.PostConstruct;

@Component
@RequiredArgsConstructor
@CommandAlias("animatronics")
public class AnimatronicsCommand extends BaseCommand {

    private final CameraManager cameraManager;
    private final CooldownUtils cooldownUtils;
    private final SkinGenerator skinGenerator;
    private final PaperCommandManager paperCommandManager;
    private final AnimationFactory animationFactory;
    private final RequestMessagesConfig requestMessagesConfig;
    private final AnimationRequestSender animationRequestSender;
    private final AnimationDataGetter animationDataGetter;

    @PostConstruct
    private void init() {
        paperCommandManager.registerCommand(this);
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("animation", context -> animationDataGetter.getAnimationNames());
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("boolean", context -> ImmutableList.of("true", "false"));
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("request_message", context -> requestMessagesConfig.getRequestMessagesMap().keySet());
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("paramname", context -> ImmutableList.of("addbot", "addplayer", "setduration"));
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
        MemberAnimationCreator animation = animationFactory.newMemberAnimationCreator(animationDataGetter.getAnimationData(anim), player.getLocation());
        animation.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
        if (bot) animation.addMember(new BotAnimationMember("steve"));
        animation.play();
    }

    @Subcommand("playanimbeta")
    @CommandPermission("animatronics.playanim")
    @Syntax("<player> <pose> <enable bot>")
    @CommandCompletion("@players @animation @boolean")
    public void playAnimBeta(CommandSender sender, String playerName, String anim, @Default("false") boolean bot) {
        Player player = Bukkit.getPlayer(playerName);
        if (player == null) return;
        if (cameraManager.isLocked(player)) return;
        if (cooldownUtils.cooldown(player, "animation", 30)) return;
        MemberAnimationCreator animation = animationFactory.newMemberAnimationCreator(animationDataGetter.getAnimationData(anim), player.getLocation());
        animation.addMember(new PlayerAnimationMember(player, "steve", cameraManager));
        if (bot) animation.addMember(new BotAnimationMember("steve"));
        animation.play();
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
    public void sendRequest(CommandSender sender, String playerFromName, String playerToName, String animName, String requestMessagesName) {
        Player playerFrom = Bukkit.getPlayer(playerFromName);
        Player playerTo = Bukkit.getPlayer(playerToName);
        if (cooldownUtils.cooldown(playerFrom, "animation", 30)) return;
        animationRequestSender.send(playerFrom, playerTo, animName, requestMessagesConfig.getRequestMessagesMap().get(requestMessagesName));
    }
}
