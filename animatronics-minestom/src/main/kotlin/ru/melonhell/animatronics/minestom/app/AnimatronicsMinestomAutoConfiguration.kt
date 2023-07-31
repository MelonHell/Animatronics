package ru.melonhell.animatronics.minestom.app

import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import
import ru.melonhell.animatronics.core.app.AnimatronicsConfiguration

@Configuration
@ComponentScan(basePackages = ["ru.melonhell.animatronics.minestom"])
@Import(AnimatronicsConfiguration::class)
class AnimatronicsMinestomAutoConfiguration