package ru.melonhell.animatronics.core.craft.wrappers

interface ItemStackFactory {
    fun createItemStack(namespacedKey: String, count: Int = 1): ItemStackWrapper
    fun createHead(count: Int = 1) = createItemStack("minecraft:player_head")
}