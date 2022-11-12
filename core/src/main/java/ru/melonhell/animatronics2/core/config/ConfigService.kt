package ru.melonhell.animatronics2.core.config

import com.fasterxml.jackson.databind.DeserializationFeature
import com.fasterxml.jackson.databind.Module
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.databind.SerializationFeature
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator
import org.springframework.stereotype.Component
import java.io.File

@Component
class ConfigService(
    serializers: List<JacksonSerializer>
) {
    private val mapper: ObjectMapper = ObjectMapper(
        YAMLFactory()
            .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
            .disable(YAMLGenerator.Feature.USE_NATIVE_TYPE_ID)
    )

    init {
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)

        for (serializer in serializers) {
            if (serializer is Module) mapper.registerModule(serializer)
        }

        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
    }

    fun <T> load(file: File, clazz: Class<T>): T {
        return mapper.readValue(file, clazz)
    }
}