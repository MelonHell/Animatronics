package ru.melonhell.animatronics.core.utils.wrappers

interface ItemStackWrapper : BaseWrapper {
    fun setCustomModelData(customModelData: Int?)
    fun setHeadTexture(texture: String?)
}