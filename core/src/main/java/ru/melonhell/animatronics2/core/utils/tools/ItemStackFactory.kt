package ru.melonhell.animatronics2.core.utils.tools

import ru.melonhell.animatronics2.core.utils.wrappers.ItemStackWrapper

interface ItemStackFactory {
    fun createItemStack(namespacedKey: String, count: Int = 1): ItemStackWrapper
    fun createHead(count: Int = 1) = createItemStack("minecraft:player_head")
}