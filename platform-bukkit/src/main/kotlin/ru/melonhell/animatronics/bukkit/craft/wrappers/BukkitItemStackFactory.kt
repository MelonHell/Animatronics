package ru.melonhell.animatronics.bukkit.craft.wrappers

import jakarta.inject.Singleton
import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackFactory
import ru.melonhell.animatronics.core.craft.wrappers.ItemStackWrapper
import java.util.*
import java.util.stream.Collectors

@Singleton
class BukkitItemStackFactory : ItemStackFactory {
    private val materials = Material.entries.stream()
        .filter { !it.isLegacy }
        .collect(Collectors.toMap({ it.key.toString() }, { it }))

    override fun createItemStack(namespacedKey: String, count: Int): ItemStackWrapper {
        val material = materials[namespacedKey] ?: throw RuntimeException("Материал $namespacedKey не найден")
        return BukkitItemStack(ItemStack(material))
    }
}