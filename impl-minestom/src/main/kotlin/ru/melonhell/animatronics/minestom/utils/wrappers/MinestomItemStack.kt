package ru.melonhell.animatronics.minestom.utils.wrappers

import net.minestom.server.entity.PlayerSkin
import net.minestom.server.item.ItemStack
import net.minestom.server.item.metadata.PlayerHeadMeta
import net.minestom.server.tag.Tag
import ru.melonhell.animatronics.core.utils.wrappers.BaseWrapper
import ru.melonhell.animatronics.core.utils.wrappers.ItemStackWrapper

class MinestomItemStack(override var handle: ItemStack) : ItemStackWrapper {
    override fun setCustomModelData(customModelData: Int?) {
        handle = handle.withMeta {
            it.customModelData(customModelData ?: 0)
        }
    }

    override fun setHeadTexture(texture: String?) {
        handle = handle.withMeta {
            it.setTag(skinTag, PlayerSkin(texture ?: "", ""))
        }
    }

    companion object {
        fun ItemStack.wrap() = MinestomItemStack(this)
        fun ItemStackWrapper.unwrap() = handle as ItemStack

        @Suppress("UNCHECKED_CAST")
        val skinTag: Tag<PlayerSkin> = PlayerHeadMeta::class.java.getDeclaredField("SKIN").apply {
            isAccessible = true
        }.get(null) as Tag<PlayerSkin>
    }

    override fun hashCode() = handle.hashCode()
    override fun equals(other: Any?): Boolean {
        if (other is BaseWrapper) return handle == other.handle
        return false
    }
}