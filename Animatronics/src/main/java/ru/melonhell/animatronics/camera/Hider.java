package ru.melonhell.animatronics.camera;

import com.comphenix.protocol.ProtocolLibrary;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@RequiredArgsConstructor
@Component
public class Hider {

//    private final SenderContainer senderContainer;

    public void hide(Player player) {
        List<? extends Player> other = Bukkit.getOnlinePlayers().stream().filter(p -> !p.equals(player)).toList();
//        senderContainer.destroySender().send(player.getEntityId(), other);
    }

    public void show(Player player) {
        for (Player other : Bukkit.getServer().getOnlinePlayers()) {
            if (ProtocolLibrary.getProtocolManager().getEntityTrackers(player).contains(other)) {
                ProtocolLibrary.getProtocolManager().updateEntity(player, Collections.singletonList(other));
            }
        }
    }
}
