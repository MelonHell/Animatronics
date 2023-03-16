package ru.melonhell.animatronics.core.config.data.models

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.utils.data.Transform

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = SkullModelConf::class, names = ["Skull"]),
    Type(value = MultiModelConf::class, names = ["MultiModel", "Multi"]),
    Type(value = AliasModelConf::class, name = "Alias")
)
abstract class ModelConf(
    var center: Vector3D? = null,
    var offset: Transform? = null
)