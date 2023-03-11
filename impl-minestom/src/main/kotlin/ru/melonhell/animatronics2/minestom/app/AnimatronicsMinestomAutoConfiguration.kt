package ru.melonhell.animatronics2.minestom.app

import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import
import ru.melonhell.animatronics2.core.app.AnimatronicsConfiguration

@Configuration
@ComponentScan(basePackages = ["ru.melonhell.animatronics2.minestom"])
@Import(AnimatronicsConfiguration::class)
class AnimatronicsMinestomAutoConfiguration