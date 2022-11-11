package ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types

import de.exlll.configlib.annotation.ConfigurationElement

@ConfigurationElement
class SoundData {
    var type = ""
    var args: Map<String, Any> = HashMap()
}