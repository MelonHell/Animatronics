package ru.melonhell.animatronics2.legacy.utils

import com.google.common.collect.ForwardingMultimap
import org.bukkit.Material
import org.bukkit.OfflinePlayer
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import java.util.*

object HeadUtils {
    fun getHead(texture: String?, owner: OfflinePlayer?, displayName: String?, lore: List<String?>?): ItemStack {
        val head = createSkull()
        val skullMeta = head.itemMeta as SkullMeta? ?: return head
        if (displayName != null) skullMeta.setDisplayName(displayName)
        if (lore != null) skullMeta.lore = lore
        setTexture(skullMeta, owner, texture)
        head.itemMeta = skullMeta
        return head
    }

    private fun createSkull(): ItemStack {
        return try {
            ItemStack(Material.valueOf("PLAYER_HEAD"))
        } catch (e: IllegalArgumentException) {
            ItemStack(Material.valueOf("SKULL_ITEM"), 1, 3.toByte().toShort())
        }
    }

    private fun setTexture(itemStack: ItemStack, owner: OfflinePlayer, texture: String) {
        val meta = itemStack.itemMeta as? SkullMeta ?: return
        setTexture(meta, owner, texture)
        itemStack.itemMeta = meta
    }

    @Suppress("UNCHECKED_CAST")
    private fun setTexture(meta: SkullMeta, owner: OfflinePlayer?, texture: String?) {
        if (texture == null && owner == null) return
        val gameProfileClass = Class.forName("com.mojang.authlib.GameProfile")
        val gameProfileConstructor = gameProfileClass.getConstructor(UUID::class.java, String::class.java)
        val propertyClass = Class.forName("com.mojang.authlib.properties.Property")
        val propertyConstructor = propertyClass.getConstructor(String::class.java, String::class.java)
        val profile = gameProfileConstructor.newInstance(owner?.uniqueId ?: UUID.randomUUID(), owner?.name)

        if (texture != null) {
            val properties =
                gameProfileClass.getMethod("getProperties").invoke(profile) as ForwardingMultimap<String, Any>
            properties.put("textures", propertyConstructor.newInstance("textures", texture))
        }
        try {
            val metaSetProfileMethod = meta.javaClass.getDeclaredMethod("setProfile", gameProfileClass)
            metaSetProfileMethod.isAccessible = true
            metaSetProfileMethod.invoke(meta, profile)
        } catch (ex: Exception) {
            val metaProfileField = meta.javaClass.getDeclaredField("profile")
            metaProfileField.isAccessible = true
            metaProfileField[meta] = profile
        }
    }
}