package ru.melonhell.animatronics2.core.config

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser

abstract class JacksonSerializer<T>(
    val clazz: Class<T>
) {
    abstract fun serialize(value: T, gen: JsonGenerator)
    abstract fun deserialize(parser: JsonParser): T
}