package ru.melonhell.animatronics2.core.config.data.requests

data class RequestMessageConf(
    val newRequest: MessageConf = MessageConf(),
    val deny: MessageConf = MessageConf(),
    val select: MessageConf = MessageConf()
)