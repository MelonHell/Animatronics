package ru.melonhell.animatronics.minestom.utils

import net.minestom.server.command.CommandSender
import net.minestom.server.entity.Player
import net.minestom.server.instance.Instance
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld
import ru.melonhell.survival.api.commands.SCommandSender
import ru.melonhell.survival.platform.minestom.MinestomSCommandSenderConverter
import ru.melonhell.survival.platform.minestom.MinestomSPlayerConverter
import ru.melonhell.survival.platform.minestom.MinestomSWorldConverter

fun CommandSender.wrap(): SCommandSender = MinestomSCommandSenderConverter.surv(this)
fun SCommandSender.unwrap(): CommandSender = MinestomSCommandSenderConverter.unsurv(this)
fun Player.wrap(): SPlayer = MinestomSPlayerConverter.surv(this)
fun SPlayer.unwrap(): Player = MinestomSPlayerConverter.unsurv(this)
fun Instance.wrap(): SWorld = MinestomSWorldConverter.surv(this)
fun SWorld.unwrap(): Instance = MinestomSWorldConverter.unsurv(this)