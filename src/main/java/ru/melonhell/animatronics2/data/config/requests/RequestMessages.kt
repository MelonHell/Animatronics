package ru.melonhell.animatronics2.data.config.requests

import de.exlll.configlib.annotation.ConfigurationElement

@ConfigurationElement
class RequestMessages {

    val newRequest = Message()
    val deny = Message()


    val select = Message()
}