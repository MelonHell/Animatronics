package ru.melonhell.animatronics2.bukkit.legacy.data.config.animation

import de.exlll.configlib.annotation.ElementType
import de.exlll.configlib.configs.yaml.YamlConfiguration
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types.AnimationData
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types.SoundData
import java.io.File

class YamlAnimationData(
    override val directory: File, override val name: String
) : YamlConfiguration(
    File(directory, "animation.yml").toPath()
), IAnimationData {

    @ElementType(AnimationData::class)
    override var animations: Map<String, AnimationData> = HashMap()

    @ElementType(SoundData::class)
    override var sounds: Map<String, SoundData> = HashMap()

    override var duration = 0
}