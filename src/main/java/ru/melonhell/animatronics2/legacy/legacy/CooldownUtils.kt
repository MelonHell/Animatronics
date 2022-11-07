package ru.melonhell.animatronics2.legacy.legacy

import org.bukkit.entity.Player
import org.bukkit.metadata.FixedMetadataValue
import org.bukkit.metadata.Metadatable
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import java.util.function.Function

@Deprecated("")
@Component
class CooldownUtils    //<editor-fold defaultstate="collapsed" desc="delombok">
    (private val javaPlugin: JavaPlugin) {
    //</editor-fold>
    var message: Function<Int, String>? =
        Function { num: Int? -> String.format("Повторное использование команды возможно через %d сек.", num) }

    operator fun set(player: Player, name: String, seconds: Int) {
        setMetadata(player, "cooldown.$name", System.currentTimeMillis() + seconds * 1000L)
    }

    fun getSeconds(player: Player, name: String): Int {
        val lastUse = getMetadata<Long>(player, "cooldown.$name") ?: return 0
        return if (lastUse <= System.currentTimeMillis()) {
            0
        } else {
            ((lastUse - System.currentTimeMillis()) / 1000).toInt()
        }
    }

    fun has(player: Player, name: String): Boolean {
        if (hasMetadata(player, "cooldown.$name")) {
            val lastUse = getMetadata<Long>(player, "cooldown.$name") ?: return false
            return lastUse >= System.currentTimeMillis()
        }
        return false
    }

    fun sendMessage(player: Player, name: String) {
        if (message != null) {
            player.sendMessage(message!!.apply(getSeconds(player, name)))
        }
    }

    fun cooldown(player: Player, name: String, seconds: Int): Boolean {
        if (player.hasPermission("op")) return false
        return if (has(player, name)) {
            sendMessage(player, name)
            true
        } else {
            set(player, name, seconds)
            false
        }
    }

    fun <T> setMetadata(target: Metadatable, key: String?, value: T) {
        target.setMetadata(key!!, FixedMetadataValue(javaPlugin, value))
    }

    fun <T> getMetadata(target: Metadatable, key: String?): T? {
        val list = target.getMetadata(key!!)
        for (value in list) {
            if (value.owningPlugin == javaPlugin) {
                return value.value() as T?
            }
        }
        return null
    }

    fun hasMetadata(target: Metadatable, key: String?): Boolean {
        return getMetadata<Any?>(target, key) != null
    }
}