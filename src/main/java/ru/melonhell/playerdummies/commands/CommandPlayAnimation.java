package ru.melonhell.playerdummies.commands;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import ru.melonhell.playerdummies.animations.PlayerAnimation;
import ru.melonhell.playerdummies.camera.CameraManager;
import ru.melonhell.playerdummies.funcs.Scheduler;
import ru.melonhell.playerdummies.legacy.wbjhlib.ConfigManager;
import ru.melonhell.playerdummies.legacy.wbjhlib.CooldownAPI;
import ru.melonhell.playerdummies.skins.SkinLoader;

@RequiredArgsConstructor
public class CommandPlayAnimation implements CommandExecutor {

    private final SkinLoader skinLoader;
    private final CameraManager cameraManager;
    private final ConfigManager configManager;
    private final Scheduler scheduler;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (args.length < 2) return false;
        Player player = Bukkit.getPlayer(args[0]);
        if (player == null) return false;
        String animName = args[1];
        if (cameraManager.isLocked(player)) return true;
        if (CooldownAPI.cooldown(player, "dance", 30)) return true;
        PlayerAnimation pa = new PlayerAnimation(animName, skinLoader, cameraManager, configManager, scheduler, player.getLocation());
        pa.addPlayer(player);
        if (args.length >= 3) {
            if (args[2].equalsIgnoreCase("bot")) {
                pa.addBot("steve");
            }
        }
        pa.play();
        return true;
    }
}
