package ru.melonhell.animatronics.core.craft.wrappers

import ru.melonhell.uma.common.internal.core.wrappers.BaseWrapper

interface ItemStackWrapper : BaseWrapper {
    fun setCustomModelData(customModelData: Int?)
    fun setHeadTexture(texture: String?)
}