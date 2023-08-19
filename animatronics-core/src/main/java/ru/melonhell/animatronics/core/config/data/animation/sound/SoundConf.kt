package ru.melonhell.animatronics.core.config.data.animation.sound

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = NbsSoundConf::class, names = ["NBS"]),
    Type(value = MinecraftSoundConf::class, names = ["Minecraft"]),
    Type(value = SexSoundConf::class, names = ["sex"]),
)
interface SoundConf