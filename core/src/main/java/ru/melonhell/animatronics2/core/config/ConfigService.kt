package ru.melonhell.animatronics2.core.config

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.*
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import com.fasterxml.jackson.databind.ser.std.StdSerializer
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper
import com.fasterxml.jackson.module.kotlin.convertValue
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.springframework.stereotype.Component
import java.io.File

@Component
class ConfigService(
    serializers: List<JacksonSerializer<*>>
) {
    private val mapper = YAMLMapper.builder()
        .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
        .disable(YAMLGenerator.Feature.USE_NATIVE_TYPE_ID)
        .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
        .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES)
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        .build()

    init {
        mapper.registerKotlinModule()
        val serializersModule = SimpleModule()
        serializers.forEach { serializersModule.addSerializer(it) }
        mapper.registerModule(serializersModule)
    }

    fun load(file: File): JsonNode {
        return mapper.readTree(file)
    }

    fun <T> load(file: File, clazz: Class<T>): T {
        return mapper.readValue(file, clazz)
    }

    fun <T> loadUpdate(file: File, obj: T) {
        mapper.readerForUpdating(obj).readValue<T>(file)
    }

    fun <T> save(file: File, value: T) {
        mapper.writeValue(file, value)
    }

    fun <T> saveMerge(file: File, value: T) {
        val old = mapper.readTree(file)
        val new = mapper.convertValue<JsonNode>(value!!)
        val merged = mapper.readerForUpdating(old).readValue<JsonNode>(new)
        mapper.writeValue(file, merged)
    }

    private fun <T> SimpleModule.addSerializer(serializer: JacksonSerializer<T>) {
        addSerializer(serializer.clazz, object : StdSerializer<T>(serializer.clazz) {
            override fun serialize(value: T, gen: JsonGenerator, provider: SerializerProvider?) =
                serializer.serialize(value, gen)
        })
        addDeserializer(serializer.clazz, object : StdDeserializer<T>(serializer.clazz) {
            override fun deserialize(jsonParser: JsonParser, ctxt: DeserializationContext?) =
                serializer.deserialize(jsonParser)
        })
    }
}