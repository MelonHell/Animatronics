package ru.melonhell.animatronics.camera;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketContainer;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.melonpacketlib.SenderContainer;

import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class Hider {

    private final SenderContainer senderContainer;

    public void hide(Player player) {
        List<Player> other = Bukkit.getOnlinePlayers().stream().filter(p -> !p.equals(player)).collect(Collectors.toList());
        senderContainer.destroySender().send(player.getEntityId(), other);
    }

    public void show(Player player) {
        for (Player other : Bukkit.getServer().getOnlinePlayers()) {
            if (ProtocolLibrary.getProtocolManager().getEntityTrackers(player).contains(other)) {
                ProtocolLibrary.getProtocolManager().updateEntity(player, Collections.singletonList(other));
            }
        }
    }
}
