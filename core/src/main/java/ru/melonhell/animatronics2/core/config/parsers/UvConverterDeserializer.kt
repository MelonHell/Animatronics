package ru.melonhell.animatronics2.core.config.parsers

import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.DeserializationContext
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.deser.std.StdDeserializer
import com.fasterxml.jackson.databind.module.SimpleModule
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer
import ru.melonhell.animatronics2.core.texture.uv.UvConverterAction
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData

@Component
class UvConverterDeserializer : SimpleModule("UvConverterDataParser"), JacksonSerializer {
    init {
        addDeserializer(UvConverterData::class.java, UvConverterDeserializer())
    }

    private inner class UvConverterDeserializer : StdDeserializer<UvConverterData>(UvConverterData::class.java) {
        override fun deserialize(parser: JsonParser, p1: DeserializationContext): UvConverterData {
            val node = parser.readValueAsTree<JsonNode>()

            val srcSizeStr = if (node.has("srcSize")) node.get("srcSize").asText().replace(" ", "") else "64,64"
            val resSizeStr = if (node.has("resSize")) node.get("resSize").asText().replace(" ", "") else "64,64"
            val (srcSizeX, srcSizeY) = srcSizeStr.split(",").map { it.toInt() }
            val (resSizeX, resSizeY) = resSizeStr.split(",").map { it.toInt() }
            val actionList: MutableList<UvConverterAction> = mutableListOf()
            for (actionNode in node.get("actions")) {
                val actionStr = actionNode.asText().replace(" ", "")
                val (src, res, rotMir) = actionStr.split("|")
                val (srcMinX, srcMinY, srcMaxX, srcMaxY) = src.split(",").map { it.toInt() }
                val (resMinX, resMinY, resMaxX, resMaxY) = res.split(",").map { it.toInt() }
                val (rotStr, mirStr) = rotMir.split(",")
                val rotate: Double = rotStr.toDouble()
                val mirror: UvConverterAction.Mirror = UvConverterAction.Mirror.valueOf(mirStr)
                actionList.add(
                    UvConverterAction(
                        srcMinX,
                        srcMinY,
                        srcMaxX,
                        srcMaxY,
                        resMinX,
                        resMinY,
                        resMaxX,
                        resMaxY,
                        rotate,
                        mirror
                    )
                )
            }
            return UvConverterData(srcSizeX, srcSizeY, resSizeX, resSizeY, actionList)
        }
    }
}