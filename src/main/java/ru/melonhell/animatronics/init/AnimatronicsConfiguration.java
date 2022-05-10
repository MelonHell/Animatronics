package ru.melonhell.animatronics.init;

import co.aikar.commands.PaperCommandManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.melonhell.animatronics.legacy.utils.CooldownUtils;
import ru.spliterash.splib.packetStand.PacketStandServiceCreator;
import ru.spliterash.splib.packetStand.domain.PacketStandService;

@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
@Configuration
public class AnimatronicsConfiguration {
    @Bean
    public CooldownUtils cooldownUtils(JavaPlugin plugin) {
        return new CooldownUtils(plugin);
    }

    @Bean
    public PaperCommandManager paperCommandManager(JavaPlugin plugin) {
        return new PaperCommandManager(plugin);
    }

    @Bean
    public PacketStandService packetStandService(JavaPlugin plugin) {
        PacketStandService packetStandService = PacketStandServiceCreator.create(plugin);
        packetStandService.load();
        return packetStandService;
    }

}
