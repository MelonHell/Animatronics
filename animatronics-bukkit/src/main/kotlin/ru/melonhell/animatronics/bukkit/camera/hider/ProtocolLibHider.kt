package ru.melonhell.animatronics.bukkit.camera.hider

import com.comphenix.protocol.PacketType.Play
import com.comphenix.protocol.ProtocolLibrary
import com.comphenix.protocol.events.ListenerPriority
import com.comphenix.protocol.events.PacketAdapter
import com.comphenix.protocol.events.PacketContainer
import com.comphenix.protocol.events.PacketEvent
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.utils.unwrap
import ru.melonhell.animatronics.core.camera.hider.Hider
import ru.melonhell.survival.api.SPlayer

@Singleton
class ProtocolLibHider @Inject constructor(
    plugin: JavaPlugin,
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

    override fun hide(player: SPlayer) {
        val bPlayer = player.unwrap()
        hiddenSet.add(bPlayer.entityId)
        bPlayer.isInvisible = true
        val container = PacketContainer(Play.Server.ENTITY_DESTROY).apply {
            intLists.write(0, mutableListOf(bPlayer.entityId))
        }
        protocolManager.getEntityTrackers(bPlayer).forEach {
            protocolManager.sendServerPacket(it, container)
        }
    }

    override fun show(player: SPlayer) {
        val bPlayer = player.unwrap()
        hiddenSet.remove(bPlayer.entityId)
        bPlayer.isInvisible = false
        Bukkit.getScheduler().runTask(plugin, Runnable {
            protocolManager.updateEntity(bPlayer, protocolManager.getEntityTrackers(bPlayer))
        })
    }

    override fun onPacketSending(event: PacketEvent) {
        val entityId = event.packet.integers.read(0)
        if (entityId in hiddenSet) event.isCancelled = true
    }
}