package ru.melonhell.animatronics2.animation

import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.animation.reader.AnimReaderFactory
import ru.melonhell.animatronics2.animation.reader.IAnimReader
import ru.melonhell.animatronics2.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.data.folder.AnimationDataGetter
import ru.melonhell.animatronics2.models.Model
import ru.melonhell.animatronics2.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.sounds.SoundPlayerFactory
import ru.melonhell.animatronics2.texture.skin.SkinLoader

@Component
class AnimationFactory(
    private val animReaderFactory: AnimReaderFactory,
    private val javaPlugin: JavaPlugin,
    private val skinLoader: SkinLoader,
    private val modelStandFactory: ModelStandFactory,
    private val soundPlayerFactory: SoundPlayerFactory,
    private val animationDataGetter: AnimationDataGetter
) {
    fun newAnimPlayer(
        model: Model,
        location: Location,
        animationReader: IAnimReader
    ): AnimPlayer {
        return AnimPlayer(model, location, animationReader, javaPlugin)
    }

    fun newAnimationPlayer(
        animationData: IAnimationData,
        models: List<Model>,
        location: Location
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
            AnimationBuilder(skinLoader, modelStandFactory, this)
        animationBuilder.animationData = animationData
        return animationBuilder
    }
}