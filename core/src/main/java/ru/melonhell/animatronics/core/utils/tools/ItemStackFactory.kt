package ru.melonhell.animatronics.core.utils.tools

import ru.melonhell.animatronics.core.utils.wrappers.ItemStackWrapper

interface ItemStackFactory {
    fun createItemStack(namespacedKey: String, count: Int = 1): ItemStackWrapper
    fun createHead(count: Int = 1) = createItemStack("minecraft:player_head")
}