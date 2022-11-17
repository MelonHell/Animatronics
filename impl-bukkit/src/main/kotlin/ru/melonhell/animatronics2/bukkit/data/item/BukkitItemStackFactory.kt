package ru.melonhell.animatronics2.bukkit.data.item

import org.bukkit.Material
import org.bukkit.inventory.ItemStack
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.minecraft.data.ItemStackFactory
import ru.melonhell.animatronics2.core.minecraft.data.ItemStackWrapper
import java.util.*
import java.util.stream.Collectors

@Component
class BukkitItemStackFactory : ItemStackFactory {
    private val materials = Arrays.stream(Material.values()).collect(Collectors.toMap({it.key.toString()}, {it}))
    override fun createItemStack(namespacedKey: String, count: Int): ItemStackWrapper {
        val material = materials[namespacedKey] ?: throw RuntimeException("Материал $namespacedKey не найден")
        return BukkitItemStackWrapper(ItemStack(material))
    }
}