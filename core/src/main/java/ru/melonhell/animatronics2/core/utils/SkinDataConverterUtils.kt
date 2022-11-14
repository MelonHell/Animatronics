package ru.melonhell.animatronics2.core.utils

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.json.JsonMapper
import java.nio.charset.StandardCharsets
import java.util.*

object SkinDataConverterUtils {
    @JvmStatic
    fun urlToTexture(url: String): String {
        val json = "{\"textures\" : {\"SKIN\" : {\"url\" : \"$url\"}}}"
        return Base64.getEncoder().encodeToString(json.toByteArray())
    }

    @JvmStatic
    fun textureToUrl(texture: String): String {
        val jsonString = String(Base64.getDecoder().decode(texture), StandardCharsets.UTF_8)
        val json: JsonNode = jsonMapper.readTree(jsonString)
        return json["textures"]["SKIN"]["url"].asText()
    }

    private val jsonMapper = JsonMapper()
}