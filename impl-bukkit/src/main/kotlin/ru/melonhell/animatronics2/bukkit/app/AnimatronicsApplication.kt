package ru.melonhell.animatronics2.bukkit.app

import org.springframework.boot.autoconfigure.SpringBootApplication
import ru.melonhell.meloncore.app.MelonCorePlugin
import ru.melonhell.meloncore.entitylib.EntityLibService
import ru.melonhell.meloncore.entitylib.impl.bukkit.BukkitEntityFactory
import ru.melonhell.meloncore.entitylib.impl.citizens.CitizensEntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory
import ru.melonhell.meloncore.packetwrapper.PacketWrapperService
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.nmsentitylib.app.NmsEntityLibPlugin
import ru.spliterash.springspigot.annotations.importSpringSpigotBeans.ImportSpringSpigotBeans

@SpringBootApplication(scanBasePackages = ["ru.melonhell.animatronics2.core", "ru.melonhell.animatronics2.bukkit"])
open class AnimatronicsApplication