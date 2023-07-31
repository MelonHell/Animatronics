package ru.melonhell.animatronics.bukkit.legacy.randomshit

import com.comphenix.protocol.PacketType
import com.comphenix.protocol.ProtocolLibrary
import com.comphenix.protocol.events.ListenerPriority
import com.comphenix.protocol.events.PacketAdapter
import com.comphenix.protocol.events.PacketEvent
import com.comphenix.protocol.wrappers.EnumWrappers
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.legacy.randomshit.events.inventory.PlayerOpenVehicleInventoryEvent
import ru.melonhell.animatronics.bukkit.legacy.randomshit.events.steer.PlayerSteerVehicleEvent
import ru.melonhell.animatronics.bukkit.legacy.randomshit.events.steer.SteerVehicleInput

@Singleton
class EventPacketListener @Inject constructor(
    plugin: JavaPlugin
) : PacketAdapter(
    plugin,
    ListenerPriority.LOWEST,
    listOf(
        PacketType.Play.Client.STEER_VEHICLE,
        PacketType.Play.Client.ENTITY_ACTION
    )
) {

    init {
        ProtocolLibrary.getProtocolManager().addPacketListener(this)
    }

    override fun onPacketReceiving(event: PacketEvent) {
        when (event.packetType) {
            PacketType.Play.Client.STEER_VEHICLE -> onSteerVehicle(event)
            PacketType.Play.Client.ENTITY_ACTION -> onEntityAction(event)
        }
    }

    private fun onSteerVehicle(event: PacketEvent) {
        val packet = event.packet
        val sideways = packet.float.readSafely(0)
        val forward = packet.float.readSafely(1)
        val jump = packet.booleans.readSafely(0)
        val unmount = packet.booleans.readSafely(1)
        val inputData = SteerVehicleInput(forward > 0, forward < 0, sideways > 0, sideways < 0, jump, unmount)
        Bukkit.getPluginManager().callEvent(PlayerSteerVehicleEvent(event.player, inputData))
    }

    private fun onEntityAction(event: PacketEvent) {
        val action = event.packet.playerActions.readSafely(0)
        if (action != EnumWrappers.PlayerAction.OPEN_INVENTORY) return
        Bukkit.getPluginManager().callEvent(PlayerOpenVehicleInventoryEvent(event.player))
    }
}