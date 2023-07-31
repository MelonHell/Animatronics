package ru.melonhell.animatronics.bukkit.app

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Import
import ru.melonhell.animatronics.core.app.AnimatronicsConfiguration

@SpringBootApplication(scanBasePackages = ["ru.melonhell.animatronics.bukkit"])
@Import(AnimatronicsConfiguration::class)
class AnimatronicsBukkitApplication