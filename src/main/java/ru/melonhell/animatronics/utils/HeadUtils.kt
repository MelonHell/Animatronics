package ru.melonhell.animatronics.utils

import org.bukkit.OfflinePlayer
import ru.melonhell.animatronics.utils.HeadUtils
import org.bukkit.inventory.meta.SkullMeta
import org.bukkit.inventory.meta.ItemMeta
import com.mojang.authlib.GameProfile
import com.mojang.authlib.properties.Property
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import java.lang.Exception
import java.lang.IllegalArgumentException
import java.util.*

object HeadUtils {
    @JvmStatic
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

    private fun setTexture(itemStack: ItemStack, owner: OfflinePlayer?, texture: String?) {
        val meta = itemStack.itemMeta as? SkullMeta ?: return
        setTexture(meta, owner, texture)
        itemStack.itemMeta = meta
    }

    private fun setTexture(meta: SkullMeta, owner: OfflinePlayer?, texture: String?) {
        if (owner == null && texture == null) return
        val profile: GameProfile = if (owner != null) GameProfile(owner.uniqueId, owner.name) else GameProfile(UUID.randomUUID(), null)
        if (texture != null) profile.properties.put("textures", Property("textures", texture))
        try {
            val metaSetProfileMethod = meta.javaClass.getDeclaredMethod("setProfile", GameProfile::class.java)
            metaSetProfileMethod.isAccessible = true
            metaSetProfileMethod.invoke(meta, profile)
        } catch (_: Exception) {
            try {
                val metaProfileField = meta.javaClass.getDeclaredField("profile")
                metaProfileField.isAccessible = true
                metaProfileField[meta] = profile
            } catch (ex: Exception) {
                ex.printStackTrace()
            }
        }
    }
}