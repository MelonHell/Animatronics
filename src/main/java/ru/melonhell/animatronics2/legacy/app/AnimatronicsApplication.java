package ru.melonhell.animatronics2.legacy.app;

import co.aikar.commands.PaperCommandManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ru.melonhell.meloncore.app.MelonCorePlugin;
import ru.melonhell.meloncore.entitylib.EntityLibService;
import ru.melonhell.meloncore.entitylib.impl.bukkit.BukkitEntityFactory;
import ru.melonhell.meloncore.entitylib.impl.citizens.CitizensEntityFactory;
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory;
import ru.melonhell.meloncore.packetwrapper.PacketWrapperService;
import ru.spliterash.springspigot.annotations.importSpringSpigotBeans.ImportSpringSpigotBeans;

@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
@SpringBootApplication(scanBasePackages = {"ru.melonhell.animatronics2"})
@ImportSpringSpigotBeans(plugin = MelonCorePlugin.class, beans = {EntityLibService.class, BukkitEntityFactory.class, CitizensEntityFactory.class, PacketEntityFactory.class, PacketWrapperService.class})
public class AnimatronicsApplication {
    @Bean
    public PaperCommandManager paperCommandManager(JavaPlugin plugin) {
        return new PaperCommandManager(plugin);
    }
}
