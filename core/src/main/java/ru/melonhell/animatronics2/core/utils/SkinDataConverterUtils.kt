package ru.melonhell.animatronics2.core.utils

import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper
import java.nio.charset.StandardCharsets
import java.util.*

object SkinDataConverterUtils {
    @JvmStatic
    fun urlToTexture(url: String): String {
        val textureRaw = "{\"textures\" : {\"SKIN\" : {\"url\" : \"$url\"}}}"
        return Base64.getEncoder().encodeToString(textureRaw.toByteArray())
    }

    @JvmStatic
    fun textureToUrl(texture: String): String {
        val decodedValue = Base64.getDecoder().decode(texture)
        val decoded = String(decodedValue, StandardCharsets.UTF_8)
        val node: JsonNode = ObjectMapper().readTree(decoded)
        return node.get("textures").get("SKIN").get("url").asText()
    }
}