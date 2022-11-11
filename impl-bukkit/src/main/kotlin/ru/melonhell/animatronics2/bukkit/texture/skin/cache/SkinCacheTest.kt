package ru.melonhell.animatronics2.bukkit.texture.skin.cache

import ru.melonhell.animatronics2.bukkit.texture.skin.SkinData

class SkinCacheTest : SkinCache() {
    private val map = HashMap<Long, SkinData>()

    override fun getSkinData(imageHash: Long): SkinData? = map[imageHash]

    override fun putSkinData(imageHash: Long, skinData: SkinData?) {
        if (skinData != null) map[imageHash] = skinData else map.remove(imageHash)
    }
}