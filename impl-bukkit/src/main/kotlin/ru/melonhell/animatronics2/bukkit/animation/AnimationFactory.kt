package ru.melonhell.animatronics2.bukkit.animation

import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.bukkit.legacy.data.folder.AnimationDataGetter
import ru.melonhell.animatronics2.bukkit.models.legacy.PlayerModel
import ru.melonhell.animatronics2.bukkit.models.legacy.SkinLoader
import ru.melonhell.animatronics2.bukkit.sounds.SoundPlayerFactory
import ru.melonhell.animatronics2.core.animation.reader.IAnimReader
import ru.melonhell.animatronics2.core.data.AbsolutePosRot

@Component
class AnimationFactory(
    private val animReaderFactory: AnimReaderFactory,
    private val javaPlugin: JavaPlugin,
    private val skinLoader: SkinLoader,
    private val soundPlayerFactory: SoundPlayerFactory,
    private val animationDataGetter: AnimationDataGetter
) {
    fun newAnimPlayer(
        model: PlayerModel,
        location: AbsolutePosRot,
        animationReader: IAnimReader
    ): AnimPlayer {
        return AnimPlayer(model, location, animationReader, javaPlugin)
    }

    fun newAnimationPlayer(
        animationData: IAnimationData,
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

    fun newAnimationBuilder(animName: String): AnimationBuilder {
        val animationData = animationDataGetter.getAnimationData(animName)
        val animationBuilder =
            AnimationBuilder(skinLoader, this)
        animationBuilder.animationData = animationData
        return animationBuilder
    }
}