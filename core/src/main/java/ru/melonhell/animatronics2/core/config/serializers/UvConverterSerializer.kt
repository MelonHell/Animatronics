package ru.melonhell.animatronics2.core.config.serializers

import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.JsonParser
import com.fasterxml.jackson.databind.JsonNode
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.JacksonSerializer
import ru.melonhell.animatronics2.core.texture.uv.UvConverterAction
import ru.melonhell.animatronics2.core.texture.uv.UvConverterData

@Component
class UvConverterSerializer : JacksonSerializer<UvConverterData>(UvConverterData::class.java) {
    override fun serialize(value: UvConverterData, gen: JsonGenerator) {
        TODO("Not yet implemented")
    }

    override fun deserialize(parser: JsonParser): UvConverterData {
        val node = parser.readValueAsTree<JsonNode>()

        val srcSizeStr = if (node.has("srcSize")) node["srcSize"].asText().replace(" ", "") else "64,64"
        val resSizeStr = if (node.has("resSize")) node["resSize"].asText().replace(" ", "") else "64,64"
        val (srcSizeX, srcSizeY) = srcSizeStr.split(",").map { it.toInt() }
        val (resSizeX, resSizeY) = resSizeStr.split(",").map { it.toInt() }
        val actionList: MutableList<UvConverterAction> = mutableListOf()
        for (actionNode in node["actions"]) {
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