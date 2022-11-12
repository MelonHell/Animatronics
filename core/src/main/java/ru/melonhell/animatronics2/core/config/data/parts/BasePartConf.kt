package ru.melonhell.animatronics2.core.config.data.parts

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.data.PosRot

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = HeadConf::class, name = "Head"),
    Type(value = MiniSkullsPartConf::class, name = "MiniSkullsPart"),
)
abstract class BasePartConf(
    var center: Vector3D = Vector3D.ZERO,
    var offset: PosRot = PosRot()
)