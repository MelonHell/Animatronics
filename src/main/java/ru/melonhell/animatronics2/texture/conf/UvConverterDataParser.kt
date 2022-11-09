package ru.melonhell.animatronics2.texture.conf

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.texture.uv.UvConverterData
import ru.spliterash.springspigot.json.JacksonModuleMarker

@Component
class UvConverterDataParser : SimpleModule("UvConverterDataParser"), JacksonModuleMarker {
    init {
        addDeserializer(UvConverterData::class.java, UvConverterDataParser())
    }

    private inner class UvConverterDataParser : StdDeserializer<UvConverterData>(UvConverterData::class.java) {
        override fun deserialize(parser: JsonParser, p1: DeserializationContext): UvConverterData {
            val node = parser.readValueAsTree<JsonNode>()

            return UvConverterData(actions = listOf());
        }
    }
}