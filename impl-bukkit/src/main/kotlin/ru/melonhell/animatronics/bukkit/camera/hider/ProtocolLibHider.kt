package ru.melonhell.animatronics.bukkit.camera.hider

import com.comphenix.protocol.PacketType.Play
import com.comphenix.protocol.ProtocolLibrary
import com.comphenix.protocol.events.ListenerPriority
import com.comphenix.protocol.events.PacketAdapter
import com.comphenix.protocol.events.PacketContainer
import com.comphenix.protocol.events.PacketEvent
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitPlayer.Companion.unwrap
import ru.melonhell.animatronics.core.camera.hider.Hider
import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper


class ProtocolLibHider(
    plugin: JavaPlugin
) : Hider, PacketAdapter(
    plugin,
    ListenerPriority.LOWEST,
    Play.Server.NAMED_ENTITY_SPAWN
) {
    private val hiddenSet = HashSet<Int>()
    private val protocolManager = ProtocolLibrary.getProtocolManager()

    init {
        protocolManager.addPacketListener(this)
    }

    override fun hide(player: PlayerWrapper) {
        val bukkitPlayer = player.unwrap()
        hiddenSet.add(bukkitPlayer.entityId)
        bukkitPlayer.isInvisible = true
        val container = PacketContainer(Play.Server.ENTITY_DESTROY).apply {
            integerArrays.write(0, intArrayOf(bukkitPlayer.entityId))
        }
        protocolManager.getEntityTrackers(bukkitPlayer).forEach {
            protocolManager.sendServerPacket(it, container)
        }
    }

    override fun show(player: PlayerWrapper) {
        val bukkitPlayer = player.unwrap()
        hiddenSet.remove(bukkitPlayer.entityId)
        bukkitPlayer.isInvisible = false
        Bukkit.getScheduler().runTask(plugin, Runnable {
            protocolManager.updateEntity(bukkitPlayer, protocolManager.getEntityTrackers(bukkitPlayer))
        })
    }

    override fun onPacketSending(event: PacketEvent) {
        val entityId = event.packet.integers.read(0)
        if (entityId in hiddenSet) event.isCancelled = true
    }
}