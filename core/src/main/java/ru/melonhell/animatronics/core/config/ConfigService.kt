package ru.melonhell.animatronics.core.config

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.*
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import com.fasterxml.jackson.databind.ser.std.StdSerializer
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import jakarta.inject.Inject
import jakarta.inject.Singleton
import java.io.File

@Singleton
class ConfigService @Inject constructor(
    serializers: Set<JacksonSerializer<*>>,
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

    fun <T : Any> load(file: File, clazz: Class<T>): T {
        return mapper.readValue(file, clazz)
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