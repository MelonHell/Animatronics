package ru.melonhell.animatronics2.core.config.data.animation.sound

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = NbsSoundConf::class, names = ["NBS"]),
    Type(value = SexSoundConf::class, names = ["sex"]),
)
abstract class SoundConf