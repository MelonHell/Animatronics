package ru.melonhell.playerdummies.init;

import org.bukkit.plugin.Plugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.melonhell.meloncore.utils.CooldownUtils;

@Configuration
public class PlayerDummiesBeans {
    @Bean
    CooldownUtils cooldownUtils(Plugin plugin){
        return new CooldownUtils(plugin);
    }
}
