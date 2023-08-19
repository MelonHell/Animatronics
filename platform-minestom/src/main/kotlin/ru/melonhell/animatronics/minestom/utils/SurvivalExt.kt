package ru.melonhell.animatronics.minestom.utils

import net.minestom.server.command.CommandSender
import net.minestom.server.entity.Player
import net.minestom.server.instance.Instance
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld
import ru.melonhell.survival.api.commands.SCommandSender
import ru.melonhell.survival.platform.minestom.MinestomSCommandSender
import ru.melonhell.survival.platform.minestom.MinestomSPlayer
import ru.melonhell.survival.platform.minestom.MinestomSWorld

fun CommandSender.wrap(): SCommandSender = MinestomSCommandSender.wrap(this)
fun SCommandSender.unwrap(): CommandSender = MinestomSCommandSender.unwrap(this)
fun Player.wrap(): SPlayer = MinestomSPlayer.wrap(this)
fun SPlayer.unwrap(): Player = MinestomSPlayer.unwrap(this)
fun Instance.wrap(): SWorld = MinestomSWorld.wrap(this)
fun SWorld.unwrap(): Instance = MinestomSWorld.unwrap(this)