package ru.melonhell.animatronics2.bukkit.utils.wrappers

import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import ru.melonhell.animatronics2.bukkit.utils.stat.SkinUtils.setTexture
import ru.melonhell.animatronics2.core.utils.wrappers.ItemStackWrapper

class BukkitItemStackWrapper(override val handle: ItemStack) : ItemStackWrapper {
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
}