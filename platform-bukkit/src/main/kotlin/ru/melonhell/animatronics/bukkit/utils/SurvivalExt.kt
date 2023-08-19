package ru.melonhell.animatronics.bukkit.utils

import org.bukkit.World
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld
import ru.melonhell.survival.api.commands.SCommandSender
import ru.melonhell.survival.platform.bukkit.BukkitSCommandSender
import ru.melonhell.survival.platform.bukkit.BukkitSPlayer
import ru.melonhell.survival.platform.bukkit.BukkitSWorld

fun CommandSender.wrap(): SCommandSender = BukkitSCommandSender.wrap(this)
fun SCommandSender.unwrap(): CommandSender = BukkitSCommandSender.unwrap(this)
fun Player.wrap(): SPlayer = BukkitSPlayer.wrap(this)
fun SPlayer.unwrap(): Player = BukkitSPlayer.unwrap(this)
fun World.wrap(): SWorld = BukkitSWorld.wrap(this)
fun SWorld.unwrap(): World = BukkitSWorld.unwrap(this)