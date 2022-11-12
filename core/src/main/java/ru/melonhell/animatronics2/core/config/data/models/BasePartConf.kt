package ru.melonhell.animatronics2.core.config.data.models

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.data.PosRot

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = HeadSkullConf::class, name = "HeadSkull"),
    Type(value = MiniSkullConf::class, name = "MiniSkull"),
    Type(value = MultiModelConf::class, name = "MultiModel"),
    Type(value = AliasModelConf::class, name = "Alias")
)
abstract class BasePartConf(
    var center: Vector3D? = null,
    var offset: PosRot? = null
)