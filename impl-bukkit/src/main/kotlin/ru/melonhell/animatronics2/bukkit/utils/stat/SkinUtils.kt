package ru.melonhell.animatronics2.bukkit.utils.stat

import com.google.common.collect.Iterables
import org.bukkit.Material
import org.bukkit.OfflinePlayer
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import ru.melonhell.animatronics2.bukkit.utils.stat.NmsUtils.getProfile
import ru.melonhell.animatronics2.bukkit.utils.stat.NmsUtils.setProfile
import ru.melonhell.skinlib.SkinProperty
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.skinlib.skinImage.impl.PropertySkinImage
import java.util.*

object SkinUtils {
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

    @JvmOverloads
    @JvmStatic
    fun SkullMeta.setTexture(texture: String?, owner: OfflinePlayer? = null) {
        if (texture == null && owner == null) return
        val profile = NmsUtils.newGameProfile(owner?.uniqueId ?: UUID(0L, 0L), owner?.name)

        if (texture != null) {
            val properties = NmsUtils.gameProfileGetProperties(profile)
            properties.put("textures", NmsUtils.newProperty("textures", texture))
        }
        setProfile(profile)
    }

    @JvmStatic
    fun Player.getSkinProperty(): SkinProperty? {
        val profile = this.getProfile()
        val properties = NmsUtils.gameProfileGetProperties(profile)
        val textures = properties["textures"]
        Iterables.getFirst(textures, null)?.let {
            val texture = it.javaClass.getMethod("getValue").invoke(it).toString()
            val signature = it.javaClass.getMethod("getSignature").invoke(it).toString()
            return SkinProperty(texture, signature)
        }
        return null
    }

    val skinOverrides = hashMapOf<UUID, SkinImage>()

    @JvmStatic
    fun Player.getSkinImage(): SkinImage? {
        skinOverrides[uniqueId]?.let { return it }
        return this.getSkinProperty()?.let { PropertySkinImage(it) }
    }
}