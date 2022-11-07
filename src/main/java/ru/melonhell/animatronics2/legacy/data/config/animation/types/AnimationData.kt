package ru.melonhell.animatronics2.legacy.data.config.animation.types

import de.exlll.configlib.annotation.ConfigurationElement

@ConfigurationElement
class AnimationData {
    var type = ""
    var args: Map<String, Any> = HashMap()
}