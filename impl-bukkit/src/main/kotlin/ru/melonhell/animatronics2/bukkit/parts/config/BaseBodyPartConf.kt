package ru.melonhell.animatronics2.bukkit.parts.config

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.parts.types.head.HeadConf
import ru.melonhell.animatronics2.bukkit.parts.types.miniSkullsPart.MiniSkullsPartConf

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = HeadConf::class, name = "Head"),
    Type(value = MiniSkullsPartConf::class, name = "MiniSkullsPart"),
)
abstract class BaseBodyPartConf(
    var center: Vector = Vector(),
    var offset: Vector = Vector()
)