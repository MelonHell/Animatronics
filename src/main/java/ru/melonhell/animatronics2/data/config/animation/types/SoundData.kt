package ru.melonhell.animatronics2.data.config.animation.types

import de.exlll.configlib.annotation.ConfigurationElement

@ConfigurationElement
class SoundData {
    var type = ""
    var args: Map<String, Any> = HashMap()
}