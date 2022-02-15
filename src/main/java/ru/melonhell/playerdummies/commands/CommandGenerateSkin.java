package ru.melonhell.playerdummies.commands;

import lombok.RequiredArgsConstructor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import ru.melonhell.playerdummies.skins.SkinGenerator;
import ru.spliterash.springspigot.commands.SpigotCommand;

@RequiredArgsConstructor
@SpigotCommand(command = "generateskin")
public class CommandGenerateSkin implements CommandExecutor {

    private final SkinGenerator skinGenerator;

    @Override
    public boolean onCommand(CommandSender sender, Command command, String s, String[] args) {
        if (args.length != 2) return false;
        String skinUrl = args[1];
        skinGenerator.generateSkinFromUrl(skinUrl, args[0], () -> {
            sender.sendMessage("skin " + args[0] + " generated");
        });
        return true;
    }
}
