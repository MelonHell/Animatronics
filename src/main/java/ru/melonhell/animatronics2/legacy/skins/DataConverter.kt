package ru.melonhell.animatronics2.legacy.skins

import com.google.gson.JsonParser
import org.springframework.stereotype.Component
import java.io.UnsupportedEncodingException
import java.nio.charset.StandardCharsets
import java.util.*

@Component
class DataConverter {
    fun nameToTexture(name: String): String {
        val textureRaw = "{\"textures\" : {\"SKIN\" : {\"url\" : \"http://textures.minecraft.net/texture/$name\"}}}"
        return Base64.getEncoder().encodeToString(textureRaw.toByteArray())
    }

    fun minecraftUrlToName(url: String?): String {
        return url!!.replace("http://textures.minecraft.net/texture/", "")
    }

    fun textureToUrl(texture: String?): String? {
        if (texture == null) return null
        val decodedValue = Base64.getDecoder().decode(texture)
        var decoded: String? = null
        try {
            decoded = String(decodedValue, StandardCharsets.UTF_8)
        } catch (e: UnsupportedEncodingException) {
            e.printStackTrace()
        }
        val parser = JsonParser()
        val rootObj = parser.parse(decoded).asJsonObject
        return rootObj.getAsJsonObject("textures").getAsJsonObject("SKIN")["url"].asString
    }
}