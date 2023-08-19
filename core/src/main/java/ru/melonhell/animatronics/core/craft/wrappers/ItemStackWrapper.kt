package ru.melonhell.animatronics.core.craft.wrappers

interface ItemStackWrapper : BaseWrapper {
    fun setCustomModelData(customModelData: Int?)
    fun setHeadTexture(texture: String?)
}