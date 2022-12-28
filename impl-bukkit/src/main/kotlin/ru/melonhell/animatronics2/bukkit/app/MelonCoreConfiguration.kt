package ru.melonhell.animatronics2.bukkit.app

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass
import org.springframework.context.annotation.Configuration
import ru.melonhell.meloncore.app.MelonCorePlugin
import ru.melonhell.meloncore.entitylib.EntityLibService
import ru.melonhell.meloncore.entitylib.impl.bukkit.BukkitEntityFactory
import ru.melonhell.meloncore.entitylib.impl.citizens.CitizensEntityFactory
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory
import ru.melonhell.meloncore.packetwrapper.PacketWrapperService
import ru.spliterash.springspigot.annotations.importSpringSpigotBeans.ImportSpringSpigotBeans

@Configuration
@ConditionalOnClass(MelonCorePlugin::class)
@ImportSpringSpigotBeans(
    plugin = MelonCorePlugin::class,
    beans = [EntityLibService::class, BukkitEntityFactory::class, CitizensEntityFactory::class, PacketEntityFactory::class, PacketWrapperService::class]
)
open class MelonCoreConfiguration