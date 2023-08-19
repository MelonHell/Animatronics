package ru.melonhell.animatronics.core.config.data.requests

data class RequestMessageConf(
    val newRequest: MessageConf = MessageConf(),
    val deny: MessageConf = MessageConf(),
    val select: MessageConf = MessageConf()
)