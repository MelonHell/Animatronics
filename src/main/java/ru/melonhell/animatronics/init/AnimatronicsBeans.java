package ru.melonhell.animatronics.init;

import org.bukkit.plugin.Plugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.melonhell.meloncore.libs.co.aikar.commands.PaperCommandManager;
import ru.melonhell.meloncore.utils.CooldownUtils;

@SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
@Configuration
public class AnimatronicsBeans {
	@Bean
	CooldownUtils cooldownUtils(Plugin plugin) {
		return new CooldownUtils(plugin);
	}
	@Bean
	PaperCommandManager paperCommandManager(Plugin plugin) {
		return new PaperCommandManager(plugin);
	}
}
