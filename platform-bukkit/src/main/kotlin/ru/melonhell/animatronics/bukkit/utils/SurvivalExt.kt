package ru.melonhell.animatronics.bukkit.utils

import org.bukkit.World
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld
import ru.melonhell.survival.api.commands.SCommandSender
import ru.melonhell.survival.platform.bukkit.BukkitSCommandSenderConverter
import ru.melonhell.survival.platform.bukkit.BukkitSPlayerConverter
import ru.melonhell.survival.platform.bukkit.BukkitSWorldConverter

fun CommandSender.wrap(): SCommandSender = BukkitSCommandSenderConverter.surv(this)
fun SCommandSender.unwrap(): CommandSender = BukkitSCommandSenderConverter.unsurv(this)
fun Player.wrap(): SPlayer = BukkitSPlayerConverter.surv(this)
fun SPlayer.unwrap(): Player = BukkitSPlayerConverter.unsurv(this)
fun World.wrap(): SWorld = BukkitSWorldConverter.surv(this)
fun SWorld.unwrap(): World = BukkitSWorldConverter.unsurv(this)