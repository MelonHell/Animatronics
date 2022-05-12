package ru.wbjh.hotcoffee.commands;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import ru.melonhell.animatronics.api.AnimatronicsAPI;
import ru.melonhell.animatronics.skins.DataConverter;
import ru.melonhell.animatronics.skins.SkinGenerator;
import ru.wbjh.hotcoffee.HotCoffee;
import ru.wbjh.hotcoffee.sex.Sex;
import ru.wbjh.hotcoffee.sex.SexRequest;
import ru.wbjh.library.api.CooldownAPI;
import ru.wbjh.library.utils.SkinUtils;

import static ru.wbjh.hotcoffee.HotCoffee.configManager;
import static ru.wbjh.hotcoffee.HotCoffee.messageSender;

public class CommandSex implements CommandExecutor {
    HotCoffee plugin;
    FileConfiguration config = configManager.get(null, "config");

    public CommandSex(HotCoffee plugin) {
        this.plugin = plugin;
    }

    private void showHelp(Player p) {
        messageSender.send(p, "help.sex");
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {


        if (strings.length >= 1) {
            if (strings[0].equalsIgnoreCase("admin")) {
                if (!commandSender.hasPermission("op")) return false;
                if (strings.length >= 3) {
                    if (strings[1].equalsIgnoreCase("fuckdoll")) {
                        Player player = Bukkit.getPlayer(strings[2]);
                        if (player == null) return false;
                        Sex.sex_with_bot(player, config.getString("sexdoll-skin"), "sex_doggy", true, () -> {
                        });
                    }
                }
            } else if (strings[0].equalsIgnoreCase("force")) {
                Player player_from = (Player) commandSender;
                String poseName = null;
                if (strings.length == 3) poseName = strings[2];
                Player player_to = Bukkit.getPlayer(strings[1]);
                CommandSexLogic.sex(player_from, player_to, poseName, true);
            } else if (strings[0].equalsIgnoreCase("skin")) {
                Player player_from = (Player) commandSender;
                if (strings.length == 1 || strings.length == 2) {
                    Player player;
                    if (strings.length == 2) {
                        if (!player_from.hasPermission("hotcoffee.admin")) {
                            showHelp(player_from);
                            return true;
                        }
                        player = Bukkit.getPlayer(strings[1]);
                        CooldownAPI.set(player, "skin", 3600);
                    } else {
                        player = player_from;
                        if (CooldownAPI.cooldown(player, "skin", 3600)) return true;
                    }
                    Runnable callback;
                    if (strings.length == 1) {
                        callback = () -> messageSender.send(player_from, "skin_generator.done");
                        messageSender.send(player, "skin_generator.msg");
                    } else {
                        callback = () -> messageSender.send(player_from, "skin_generator_other.done", player.getName());
                        messageSender.send(player_from, "skin_generator_other.msg", player.getName());
                    }
                    SkinGenerator skinGenerator = AnimatronicsAPI.getService(SkinGenerator.class);
                    DataConverter dataConverter = AnimatronicsAPI.getService(DataConverter.class);
                    skinGenerator.generateSkinFromMinecraftUrl(dataConverter.textureToUrl(SkinUtils.getSkin(player)), callback);
                }
            } else if (strings[0].equalsIgnoreCase("gender")) {
                Player player_from = (Player) commandSender;
                SexRequest.setGender(player_from);
            } else if (strings[0].equalsIgnoreCase("kit-start")) {
                Player player_from = (Player) commandSender;
                if (CooldownAPI.cooldown(player_from, "kit-start", 120)) return true;
                Sex.sex_with_bot(player_from, config.getString("kit-start-skin"), "sex_doggy", false, () -> {
                });
            } else {
                Player player_from = (Player) commandSender;
                if (strings.length <= 2) {
                    String poseName = null;
                    if (strings.length == 2) poseName = strings[1];
                    CommandSexLogic.sex(player_from, Bukkit.getPlayer(strings[0]), poseName, false);
                } else showHelp(player_from);
            }
        }
        return true;
    }
}
