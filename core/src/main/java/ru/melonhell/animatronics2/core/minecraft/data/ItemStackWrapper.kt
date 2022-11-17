package ru.melonhell.animatronics2.core.minecraft.data

abstract class ItemStackWrapper {
    abstract val handle: Any
    abstract fun setCustomModelData(customModelData: Int?)
    abstract fun setHeadTexture(texture: String?)
}