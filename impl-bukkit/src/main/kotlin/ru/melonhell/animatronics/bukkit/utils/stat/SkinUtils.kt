package ru.melonhell.animatronics.bukkit.utils.stat

import com.destroystokyo.paper.profile.ProfileProperty
import org.bukkit.Bukkit
import org.bukkit.Material
import org.bukkit.OfflinePlayer
import org.bukkit.entity.Player
import org.bukkit.inventory.ItemStack
import org.bukkit.inventory.meta.SkullMeta
import ru.melonhell.skinlib.SkinProperty
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.skinlib.skinImage.impl.PropertySkinImage
import java.util.*

object SkinUtils {
    fun getHead(
        texture: String?,
        owner: OfflinePlayer? = null,
        displayName: String? = null,
        lore: List<String?>? = null
    ): ItemStack {
        val head = ItemStack(Material.PLAYER_HEAD)
        val skullMeta = head.itemMeta as SkullMeta? ?: return head
        if (displayName != null) skullMeta.setDisplayName(displayName)
        if (lore != null) skullMeta.lore = lore
        skullMeta.setTexture(texture, owner)
        head.itemMeta = skullMeta
        return head
    }

    fun ItemStack.setTexture(texture: String?, owner: OfflinePlayer? = null) {
        val meta = itemMeta as? SkullMeta ?: return
        meta.setTexture(texture, owner)
        itemMeta = meta
    }

    fun SkullMeta.setTexture(texture: String?, owner: OfflinePlayer? = null) {
        if (texture == null && owner == null) return
        val profile = Bukkit.createProfile(owner?.uniqueId ?: UUID(0L, 0L), owner?.name)
        if (texture != null) profile.properties.add(ProfileProperty("textures", texture))
        playerProfile = profile
    }

    fun Player.getSkinProperty(): SkinProperty? {
        val properties = playerProfile.properties
        properties.firstOrNull()?.let {
            return SkinProperty(it.value, it.signature ?: "")
        }
        return null
    }

    val skinOverrides = hashMapOf<UUID, SkinImage>()

    fun Player.getSkinImage(): SkinImage? {
        skinOverrides[uniqueId]?.let { return it }
        return this.getSkinProperty()?.let { PropertySkinImage(it) }
    }
}