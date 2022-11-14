package ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.data

data class Skin(
    val id: Int,
    val uuid: String,
    val name: String,
    val data: SkinData,
    val timestamp: Long,
    val private: Boolean,
    val views: Int,
    val accountId: Int,
    val delayInfo: DelayInfo
)