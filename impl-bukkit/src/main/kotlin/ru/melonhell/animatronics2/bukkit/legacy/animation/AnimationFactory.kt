package ru.melonhell.animatronics2.bukkit.legacy.animation

import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.sounds.SoundPlayerFactory
import ru.melonhell.animatronics2.core.animation.reader.IAnimReader
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.legacy.PlayerModel
import ru.melonhell.animatronics2.core.models.legacy.PlayerModelFactory

@Component
class AnimationFactory(
    private val animReaderFactory: AnimReaderFactory,
    private val javaPlugin: JavaPlugin,
    private val soundPlayerFactory: SoundPlayerFactory,
    private val animationDataService: AnimationDataService,
    private val playerModelFactory: PlayerModelFactory
) {
    fun newAnimPlayer(
        model: PlayerModel,
        location: AbsolutePosRot,
        animationReader: IAnimReader
    ): AnimPlayer {
        return AnimPlayer(model, location, animationReader, javaPlugin)
    }

    fun newAnimationPlayer(
        animationData: AnimationConf,
        models: List<PlayerModel>,
        location: AbsolutePosRot
    ): AnimationPlayer {
        return AnimationPlayer(
            animationData,
            models,
            location,
            javaPlugin,
            animReaderFactory,
            soundPlayerFactory
        )
    }

    fun newAnimationBuilder(anim: AnimationConf): AnimationBuilder {
        val animationBuilder = AnimationBuilder(this, playerModelFactory)
        animationBuilder.animationData = anim
        return animationBuilder
    }

    fun newAnimationBuilder(animName: String): AnimationBuilder {
        val anim = animationDataService.getAnimationData(animName)
        return newAnimationBuilder(anim)
    }
}