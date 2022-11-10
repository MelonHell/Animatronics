package ru.melonhell.animatronics2.utils

import com.google.common.collect.ForwardingMultimap
import org.bukkit.Material
import org.bukkit.OfflinePlayer
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import java.util.*

object HeadUtils {
    // GameProfile
    private val gameProfileClass = Class.forName("com.mojang.authlib.GameProfile")
    private val gameProfileConstructor = gameProfileClass.getConstructor(UUID::class.java, String::class.java)
    private val gameProfileGetPropertiesMethod = gameProfileClass.getMethod("getProperties")

    // Property
    private val propertyClass = Class.forName("com.mojang.authlib.properties.Property")
    private val propertyConstructor = propertyClass.getConstructor(String::class.java, String::class.java)

    // SkullMeta
    private val metaSetProfileMethod = SkullMeta::class.java.getDeclaredMethod("setProfile", gameProfileClass)
    private val metaProfileField = SkullMeta::class.java.getDeclaredField("profile")

    @JvmOverloads
    @JvmStatic
    fun getHead(
        texture: String?,
        owner: OfflinePlayer? = null,
        displayName: String? = null,
        lore: List<String?>? = null
    ): ItemStack {
        val head = createSkull()
        val skullMeta = head.itemMeta as SkullMeta? ?: return head
        if (displayName != null) skullMeta.setDisplayName(displayName)
        if (lore != null) skullMeta.lore = lore
        skullMeta.setTexture(texture, owner)
        head.itemMeta = skullMeta
        return head
    }

    @Suppress("DEPRECATION")
    @JvmOverloads
    @JvmStatic
    fun createSkull(amount: Int = 1): ItemStack {
        return try {
            ItemStack(Material.valueOf("PLAYER_HEAD"), amount)
        } catch (e: IllegalArgumentException) {
            ItemStack(Material.valueOf("SKULL_ITEM"), amount, 3.toShort())
        }
    }

    @JvmOverloads
    @JvmStatic
    fun ItemStack.setTexture(texture: String?, owner: OfflinePlayer? = null) {
        val meta = itemMeta as? SkullMeta ?: return
        meta.setTexture(texture, owner)
        itemMeta = meta
    }

    @Suppress("UNCHECKED_CAST")
    @JvmOverloads
    @JvmStatic
    fun SkullMeta.setTexture(texture: String?, owner: OfflinePlayer? = null) {
        if (texture == null && owner == null) return
        val profile = gameProfileConstructor.newInstance(owner?.uniqueId ?: UUID(0L, 0L), owner?.name)

        if (texture != null) {
            val properties = gameProfileGetPropertiesMethod.invoke(profile) as ForwardingMultimap<String, Any>
            properties.put("textures", propertyConstructor.newInstance("textures", texture))
        }
        try {
            metaSetProfileMethod.isAccessible = true
            metaSetProfileMethod.invoke(this, profile)
        } catch (ex: Exception) {
            metaProfileField.isAccessible = true
            metaProfileField[this] = profile
        }
    }
}