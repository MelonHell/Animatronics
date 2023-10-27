package ru.melonhell.animatronics.bukkit.camera.hider

import com.comphenix.protocol.PacketType.Play
import com.comphenix.protocol.ProtocolLibrary
import com.comphenix.protocol.events.ListenerPriority
import com.comphenix.protocol.events.PacketAdapter
import com.comphenix.protocol.events.PacketContainer
import com.comphenix.protocol.events.PacketEvent
import dev.lone.cosmeticscore.api.temporary.CosmeticAccessor
import dev.lone.cosmeticscore.api.temporary.CosmeticsCoreApi
import dev.lone.cosmeticscore.api.temporary.exceptions.CosmeticException
import org.bukkit.Bukkit
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitPlayer.Companion.unwrap
import ru.melonhell.animatronics.core.camera.hider.Hider
import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper
import java.util.UUID

@Component
class ProtocolLibHider(
    plugin: JavaPlugin,
    private val cosmeticsCoreApi: CosmeticsCoreApi
) : Hider, PacketAdapter(
    plugin,
    ListenerPriority.LOWEST,
    Play.Server.NAMED_ENTITY_SPAWN
) {

    private val hiddenSet = HashSet<Int>()
    private val protocolManager = ProtocolLibrary.getProtocolManager()
    private val cosmeticsMap = HashMap<UUID, ArrayList<CosmeticAccessor>>()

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
        val equippedCosmeticsAccessors: MutableList<CosmeticAccessor> = cosmeticsCoreApi.getEquippedCosmeticsAccessors(bukkitPlayer) as MutableList<CosmeticAccessor>
        val cosmeticAccessors = arrayListOf<CosmeticAccessor>()
        cosmeticsMap[bukkitPlayer.uniqueId] = cosmeticAccessors
        val unequipped = arrayListOf<String>()
        equippedCosmeticsAccessors.forEach {
            if (it.isEquipped && !unequipped.contains(it.key)) cosmeticAccessors.add(it)
            unequipped.add(it.key)
            it.unequip()
        }
        CosmeticsCoreApi.newCosmeticAccessor(null, bukkitPlayer)
    }

    override fun show(player: PlayerWrapper) {
        val bukkitPlayer = player.unwrap()
        hiddenSet.remove(bukkitPlayer.entityId)
        bukkitPlayer.isInvisible = false
        Bukkit.getScheduler().runTask(plugin, Runnable {
            protocolManager.updateEntity(bukkitPlayer, protocolManager.getEntityTrackers(bukkitPlayer))
        })
        val cosmeticAccessors = cosmeticsMap.remove(bukkitPlayer.uniqueId)
        try {
            cosmeticAccessors?.forEach { it.equip() }
        } catch (e: CosmeticException) {
            // Крч не получилось надеть косметику обратно да и хуй с ним,
            // скорее всего это из-за того что игрок уже ливнул с сервера
        }
    }

    override fun onPacketSending(event: PacketEvent) {
        val entityId = event.packet.integers.read(0)
        if (entityId in hiddenSet) event.isCancelled = true
    }
}