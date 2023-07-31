package ru.melonhell.animatronics.minestom.utils.tools

import net.minestom.server.item.ItemStack
import net.minestom.server.item.Material
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackWrapper
import ru.melonhell.animatronics.minestom.utils.wrappers.MinestomItemStack

@Component
class MinestomItemStackFactory : ItemStackFactory {
    override fun createItemStack(namespacedKey: String, count: Int): ItemStackWrapper {
        val stack = ItemStack.builder(Material.fromNamespaceId(namespacedKey)!!).amount(count).build()
        return MinestomItemStack(stack)
    }
}