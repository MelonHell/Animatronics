package ru.melonhell.animatronics2.minestom.utils.wrappers

import net.minestom.server.entity.PlayerSkin
import net.minestom.server.item.ItemStack
import net.minestom.server.item.metadata.PlayerHeadMeta
import net.minestom.server.tag.Tag
import ru.melonhell.animatronics2.core.utils.wrappers.ItemStackWrapper

class MinestomItemStackWrapper(override var handle: ItemStack) : ItemStackWrapper {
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
        @Suppress("UNCHECKED_CAST")
        val skinTag: Tag<PlayerSkin> = PlayerHeadMeta::class.java.getDeclaredField("SKIN").apply {
            isAccessible = true
        }.get(null) as Tag<PlayerSkin>
    }
}