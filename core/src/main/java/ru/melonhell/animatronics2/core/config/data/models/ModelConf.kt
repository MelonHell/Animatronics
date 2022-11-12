package ru.melonhell.animatronics2.core.config.data.models

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics2.core.config.data.models.skulls.HeadSkullModelConf
import ru.melonhell.animatronics2.core.config.data.models.skulls.MiniSkullModelConf
import ru.melonhell.animatronics2.core.data.PosRot

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = MultiModelConf::class, name = "Multi"),
    Type(value = MiniSkullModelConf::class, name = "MiniSkull"),
    Type(value = HeadSkullModelConf::class, name = "HeadSkull"),
)
abstract class ModelConf(
    var center: Vector3D = Vector3D.ZERO,
    var offset: PosRot = PosRot()
)