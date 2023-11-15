package ru.melonhell.animatronics.bukkit.camera.hider

import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import ru.melonhell.animatronics.core.camera.hider.Hider

@Configuration
class HiderConfiguration {
    @Bean
    fun hider(javaPlugin: JavaPlugin): Hider {
        return if (Bukkit.getPluginManager().getPlugin("CosmeticsCore") != null) {
            CosmeticsCoreProtocolLibHider(javaPlugin, dev.lone.cosmeticscore.api.temporary.CosmeticsCoreApi())
        } else {
            ProtocolLibHider(javaPlugin)
        }
    }
}