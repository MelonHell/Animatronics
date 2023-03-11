package ru.melonhell.animatronics2.minestom.utils.tools

import net.minestom.server.item.ItemStack
import net.minestom.server.item.Material
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.tools.ItemStackFactory
import ru.melonhell.animatronics2.core.utils.wrappers.ItemStackWrapper
import ru.melonhell.animatronics2.minestom.utils.wrappers.MinestomItemStackWrapper

@Component
class MinestomItemStackFactory : ItemStackFactory {
    override fun createItemStack(namespacedKey: String, count: Int): ItemStackWrapper {
        val stack = ItemStack.builder(Material.fromNamespaceId(namespacedKey)!!).amount(count).build()
        return MinestomItemStackWrapper(stack)
    }
}