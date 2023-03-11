package ru.melonhell.animatronics2.core.utils.wrappers

interface ItemStackWrapper {
    val handle: Any
    fun setCustomModelData(customModelData: Int?)
    fun setHeadTexture(texture: String?)
}