package ru.melonhell.animatronics.minestom.craft.tools

import jakarta.inject.Singleton
import net.minestom.server.item.ItemStack
import net.minestom.server.item.Material
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackWrapper
import ru.melonhell.animatronics.minestom.craft.wrappers.MinestomItemStack

@Singleton
class MinestomItemStackFactory : ItemStackFactory {
    override fun createItemStack(namespacedKey: String, count: Int): ItemStackWrapper {
        val stack = ItemStack.builder(Material.fromNamespaceId(namespacedKey)!!).amount(count).build()
        return MinestomItemStack(stack)
    }
}