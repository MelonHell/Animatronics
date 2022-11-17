package ru.melonhell.animatronics2.core.minecraft.data

interface ItemStackFactory {
    fun createItemStack(namespacedKey: String, count: Int = 1): ItemStackWrapper
    fun createHead(count: Int = 1) = createItemStack("minecraft:player_head")
}