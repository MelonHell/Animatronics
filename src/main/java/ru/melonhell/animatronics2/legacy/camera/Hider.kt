package ru.melonhell.animatronics2.legacy.camera

import com.comphenix.protocol.ProtocolLibrary
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.meloncore.packetwrapper.PacketWrapperService
import ru.melonhell.meloncore.packetwrapper.packets.clientbound.entityDestroy.EntityDestroyWrapper

@Component
class Hider    //<editor-fold defaultstate="collapsed" desc="delombok">
//</editor-fold>
    (private val packetWrapperService: PacketWrapperService) {
    //<editor-fold defaultstate="collapsed" desc="delombok">
    //    private final SenderContainer senderContainer;
    //</editor-fold>
    fun hide(player: Player) {
        val other = Bukkit.getOnlinePlayers().stream().filter { p: Player -> p != player }.map { p: Player? -> p }
            .toList()
        packetWrapperService.send(EntityDestroyWrapper(player.entityId), other)
    }

    fun show(player: Player?) {
        for (other in Bukkit.getServer().onlinePlayers) {
            if (ProtocolLibrary.getProtocolManager().getEntityTrackers(player).contains(other)) {
                ProtocolLibrary.getProtocolManager().updateEntity(player, listOf(other))
            }
        }
    }
}