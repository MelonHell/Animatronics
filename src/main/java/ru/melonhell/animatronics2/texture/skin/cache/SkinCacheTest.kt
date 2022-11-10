package ru.melonhell.animatronics2.texture.skin.cache

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.texture.skin.SkinData

@Component
class SkinCacheTest : SkinCache() {
    private val map = HashMap<Long, SkinData>()

    override fun getSkinData(imageHash: Long): SkinData? = map[imageHash]

    override fun putSkinData(imageHash: Long, skinData: SkinData?) {
        if (skinData != null) map[imageHash] = skinData else map.remove(imageHash)
    }
}