package ru.melonhell.animatronics2.legacy.camera;

import com.comphenix.protocol.ProtocolLibrary;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.meloncore.packetwrapper.PacketWrapperService;
import ru.melonhell.meloncore.packetwrapper.packets.clientbound.entityDestroy.EntityDestroyWrapper;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
@Component
public class Hider {

    private final PacketWrapperService packetWrapperService;
//    private final SenderContainer senderContainer;

    public void hide(Player player) {
        List<Player> other = Bukkit.getOnlinePlayers().stream().filter(p -> !p.equals(player)).map(p -> (Player) p).toList();
        packetWrapperService.send(new EntityDestroyWrapper(player.getEntityId()), other);
    }

    public void show(Player player) {
        for (Player other : Bukkit.getServer().getOnlinePlayers()) {
            if (ProtocolLibrary.getProtocolManager().getEntityTrackers(player).contains(other)) {
                ProtocolLibrary.getProtocolManager().updateEntity(player, Collections.singletonList(other));
            }
        }
    }
}
