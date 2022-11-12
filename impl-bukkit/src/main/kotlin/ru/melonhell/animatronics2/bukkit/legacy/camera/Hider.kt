package ru.melonhell.animatronics2.bukkit.legacy.camera

import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.meloncore.packetwrapper.PacketWrapperService
import ru.melonhell.meloncore.packetwrapper.packets.clientbound.entityDestroy.EntityDestroyWrapper

@Component
class Hider(
    private val packetWrapperService: PacketWrapperService
) {

    //    private final SenderContainer senderContainer;

    fun hide(player: Player) {
        val other = Bukkit.getOnlinePlayers().stream().filter { p: Player -> p != player }.map { p: Player? -> p }
            .toList()
        packetWrapperService.send(EntityDestroyWrapper(player.entityId), other)
    }

    fun show(player: Player) {
        for (other in Bukkit.getServer().onlinePlayers) {
            other.showPlayer(player)
        }
    }
}