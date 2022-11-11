package ru.melonhell.animatronics2.bukkit.animation

import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.animation.reader.AnimReaderFactory
import ru.melonhell.animatronics2.bukkit.animation.reader.IAnimReader
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.bukkit.legacy.data.folder.AnimationDataGetter
import ru.melonhell.animatronics2.bukkit.models.Model
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.sounds.SoundPlayerFactory
import ru.melonhell.animatronics2.bukkit.texture.skin.SkinLoader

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
    ): ru.melonhell.animatronics2.bukkit.animation.AnimPlayer {
        return ru.melonhell.animatronics2.bukkit.animation.AnimPlayer(model, location, animationReader, javaPlugin)
    }

    fun newAnimationPlayer(
        animationData: IAnimationData,
        models: List<Model>,
        location: Location
    ): ru.melonhell.animatronics2.bukkit.animation.AnimationPlayer {
        return ru.melonhell.animatronics2.bukkit.animation.AnimationPlayer(
            animationData,
            models,
            location,
            javaPlugin,
            animReaderFactory,
            soundPlayerFactory
        )
    }

    fun newAnimationBuilder(animName: String): ru.melonhell.animatronics2.bukkit.animation.AnimationBuilder {
        val animationData = animationDataGetter.getAnimationData(animName)
        val animationBuilder =
            ru.melonhell.animatronics2.bukkit.animation.AnimationBuilder(skinLoader, modelStandFactory, this)
        animationBuilder.animationData = animationData
        return animationBuilder
    }
}