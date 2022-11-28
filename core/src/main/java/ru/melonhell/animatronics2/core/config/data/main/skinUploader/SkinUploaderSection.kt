package ru.melonhell.animatronics2.core.config.data.main.skinUploader

import com.fasterxml.jackson.annotation.JsonSubTypes
import com.fasterxml.jackson.annotation.JsonSubTypes.Type
import com.fasterxml.jackson.annotation.JsonTypeInfo

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes(
    Type(value = SkinUploaderSectionMineskin::class, name = "Mineskin")
)
abstract class SkinUploaderSection