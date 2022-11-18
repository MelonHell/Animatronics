package ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin

import com.fasterxml.jackson.databind.node.JsonNodeFactory
import com.fasterxml.jackson.databind.node.ObjectNode
import com.google.common.base.Strings
import org.apache.http.entity.mime.MultipartEntityBuilder

class SkinOptions @JvmOverloads constructor(
    val name: String = "",
    val variant: Variant = Variant.AUTO,
    val visibility: Visibility = Visibility.PUBLIC
) {

    @Deprecated("")
    fun toUrlParam(): String {
        return String.format(URL_FORMAT, name, variant.id, visibility.id)
    }

    fun toJson(): ObjectNode {
        val json = JsonNodeFactory.instance.objectNode()
        if (!Strings.isNullOrEmpty(name)) {
            json.put("name", name)
        }
        if (variant != Variant.AUTO) {
            json.put("variant", variant.id)
        }
        json.put("visibility", visibility.id)
        return json
    }

    fun addAsData(entityBuilder: MultipartEntityBuilder) {
        if (!Strings.isNullOrEmpty(name)) {
            entityBuilder.addTextBody("name", name)
        }
        if (variant != Variant.AUTO) {
            entityBuilder.addTextBody("variant", variant.id)
        }
        entityBuilder.addTextBody("visibility", visibility.id.toString())
    }

    companion object {
        private const val URL_FORMAT = "name=%s&model=%s&visibility=%s"
    }
}