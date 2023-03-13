package ru.melonhell.animatronics.bukkit.utils.wrappers

import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import ru.melonhell.animatronics.bukkit.utils.stat.SkinUtils.setTexture
import ru.melonhell.animatronics.core.utils.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.utils.wrappers.ItemStackWrapper

class BukkitItemStack(override val handle: ItemStack) : ItemStackWrapper {
    override fun setCustomModelData(customModelData: Int?) {
        val itemMeta = handle.itemMeta!!
        itemMeta.setCustomModelData(customModelData)
        handle.itemMeta = itemMeta
    }

    override fun setHeadTexture(texture: String?) {
        val itemMeta = handle.itemMeta as SkullMeta
        itemMeta.setTexture(texture)
        handle.itemMeta = itemMeta
    }

    companion object {
        fun ItemStack.wrap() = BukkitItemStack(this)
        fun ItemStackWrapper.unwrap() = handle as ItemStack
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}