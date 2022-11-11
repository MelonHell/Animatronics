package ru.melonhell.animatronics2.bukkit.texture.skin

import com.google.gson.JsonParser
import java.nio.charset.StandardCharsets
import java.util.*

object SkinDataConverter {
    @JvmStatic
    fun urlToTexture(url: String): String {
        val textureRaw = "{\"textures\" : {\"SKIN\" : {\"url\" : \"$url\"}}}"
        return Base64.getEncoder().encodeToString(textureRaw.toByteArray())
    }

    @JvmStatic
    fun textureToUrl(texture: String): String {
        val decodedValue = Base64.getDecoder().decode(texture)
        val decoded = String(decodedValue, StandardCharsets.UTF_8)
        val rootObj = JsonParser().parse(decoded).asJsonObject
        return rootObj.getAsJsonObject("textures").getAsJsonObject("SKIN")["url"].asString
    }
}