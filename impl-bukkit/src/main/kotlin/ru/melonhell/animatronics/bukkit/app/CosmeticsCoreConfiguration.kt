package ru.melonhell.animatronics.bukkit.app

import dev.lone.cosmeticscore.api.temporary.CosmeticsCoreApi
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class CosmeticsCoreConfiguration {
    @Bean
    fun cosmeticsCoreApi() = CosmeticsCoreApi()
}