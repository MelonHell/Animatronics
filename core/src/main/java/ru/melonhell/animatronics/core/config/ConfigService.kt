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
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import java.io.File
import java.util.regex.Pattern

@Component
class ConfigService(
    private val dataFolderProvider: DataFolderProvider,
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

    fun absolute(file: File): File {
        return File(dataFolderProvider.dataFolder, file.toString())
    }

    fun load(file: File): JsonNode {
        return mapper.readTree(absolute(file))
    }

    fun <T : Any> load(file: File, clazz: Class<T>): T {
        return mapper.readValue(absolute(file), clazz)
    }

    fun <T : Any> loadAbsolute(file: File, clazz: Class<T>): T {
        return mapper.readValue(file, clazz)
    }

    fun <T : Any> save(file: File, value: T) {
        mapper.writeValueWithComments(absolute(file), value)
    }

    fun exists(file: File): Boolean {
        return absolute(file).exists()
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

    private fun ObjectMapper.writeValueWithComments(resultFile: File, value: Any, suffix: String = "_") {
        val pattern = Pattern.compile("(?<spaces>\\s*)\\S+${suffix}: \"(?<comment>.+)\"")
        val result = ArrayList<String>()
        writeValueAsString(value).lineSequence().forEach { line ->
            val matcher = pattern.matcher(line)
            if (matcher.matches()) {
                val spaces = matcher.group("spaces")
                val comment = matcher.group("comment").split("\\n")
                comment.forEach { result.add("$spaces# $it") }
            } else {
                result.add(line)
            }
        }
        resultFile.writeText(result.joinToString("\n"))
    }
}