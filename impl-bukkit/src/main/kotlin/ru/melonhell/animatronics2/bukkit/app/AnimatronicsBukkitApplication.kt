package ru.melonhell.animatronics2.bukkit.app

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.context.annotation.Import
import ru.melonhell.animatronics2.core.app.AnimatronicsConfiguration

@SpringBootApplication(scanBasePackages = ["ru.melonhell.animatronics2.bukkit"])
@Import(AnimatronicsConfiguration::class)
class AnimatronicsBukkitApplication