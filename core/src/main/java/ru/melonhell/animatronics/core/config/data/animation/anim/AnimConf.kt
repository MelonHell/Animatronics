package ru.melonhell.animatronics.core.config.data.animation.anim

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = MineImatorConf::class, names = ["MineImator"]),
    Type(value = BedrockAnimConf::class, names = ["Bedrock"]),
    Type(value = BlockBenchAnimConf::class, names = ["BlockBench"]),
    Type(value = ColladaAnimConf::class, names = ["Collada"]),
)
abstract class AnimConf