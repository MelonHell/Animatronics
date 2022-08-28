package ru.melonhell.animatronics.init;

import co.aikar.commands.PaperCommandManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import ru.melonhell.melonpacketlib.PacketEntityService;
import ru.melonhell.melonpacketlib.SenderContainer;
import ru.melonhell.melonpacketlib.init.MelonPacketLibPlugin;

@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
@SpringBootApplication(scanBasePackages = {"ru.melonhell.animatronics"})
public class AnimatronicsApplication {
    @Bean
    public PaperCommandManager paperCommandManager(JavaPlugin plugin) {
        return new PaperCommandManager(plugin);
    }

    @Bean
    public PacketEntityService packetEntityService() {
        return JavaPlugin.getPlugin(MelonPacketLibPlugin.class).getService(PacketEntityService.class);
    }

    @Bean
    public SenderContainer senderContainer() {
        return JavaPlugin.getPlugin(MelonPacketLibPlugin.class).getService(SenderContainer.class);
    }
}
