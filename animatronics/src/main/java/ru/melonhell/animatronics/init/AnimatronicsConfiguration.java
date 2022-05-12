package ru.melonhell.animatronics.init;

import co.aikar.commands.PaperCommandManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.melonhell.animatronics.legacy.utils.CooldownUtils;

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
}
