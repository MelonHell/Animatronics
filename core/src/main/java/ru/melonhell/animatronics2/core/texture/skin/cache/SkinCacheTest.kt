package ru.melonhell.animatronics2.core.texture.skin.cache

import ru.melonhell.animatronics2.core.texture.skin.SkinData

class SkinCacheTest : SkinCache() {
    private val map = HashMap<Long, SkinData>()

    override suspend fun getSkinData(imageHash: Long): SkinData? = map[imageHash]

    override suspend fun putSkinData(imageHash: Long, skinData: SkinData?) {
        if (skinData != null) map[imageHash] = skinData else map.remove(imageHash)
    }
}