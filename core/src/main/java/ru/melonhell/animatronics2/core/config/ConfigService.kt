package ru.melonhell.animatronics2.core.config

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.*
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import com.fasterxml.jackson.databind.ser.std.StdSerializer
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator
import com.fasterxml.jackson.module.kotlin.registerKotlinModule
import org.springframework.stereotype.Component
import java.io.File

@Component
class ConfigService(
    serializers: List<JacksonSerializer<*>>
) {
    private val mapper: ObjectMapper = ObjectMapper(
        YAMLFactory()
            .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
            .disable(YAMLGenerator.Feature.USE_NATIVE_TYPE_ID)
    )

    init {
        mapper.registerKotlinModule()
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)

        val module = SimpleModule()
        serializers.forEach { module.addSerializer(it) }
        mapper.registerModule(module)

        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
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