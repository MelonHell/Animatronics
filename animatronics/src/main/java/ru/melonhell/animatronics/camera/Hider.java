package ru.melonhell.animatronics.camera;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketContainer;
import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.util.Collections;

@RequiredArgsConstructor
@Component
public class Hider {

    private final JavaPlugin plugin;

    // TODO поддержка других версий
    public void hide(Player player) {
        PacketContainer packetContainer = new PacketContainer(PacketType.Play.Server.ENTITY_DESTROY);
        packetContainer.getIntLists().writeSafely(0, Collections.singletonList(player.getEntityId()));
        for (Player other : Bukkit.getServer().getOnlinePlayers()) {
            if (!other.getName().equalsIgnoreCase(player.getName())) {
                try {
                    ProtocolLibrary.getProtocolManager().sendServerPacket(other, packetContainer);
                } catch (InvocationTargetException e) {
                    e.printStackTrace();
                }
//				NmsUtils.getInstance().showTab(other, player);
            }
        }
    }

    public void show(Player player) {
        for (Player other : Bukkit.getServer().getOnlinePlayers()) {
            if (ProtocolLibrary.getProtocolManager().getEntityTrackers(player).contains(other)) {
                ProtocolLibrary.getProtocolManager().updateEntity(player, Collections.singletonList(other));
            }
        }
    }
}
