package ru.melonhell.animatronics.legacy;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.PacketStandService;
import ru.spliterash.splib.packetStand.domain.whoSee.AllWhoSee;

@Component
@RequiredArgsConstructor
public class PlayerModelFactory {
    private final PacketStandService packetStandService;
    public PlayerModel newPlayerModel(Location location) {
        PacketStandGroup group = packetStandService.createGroup(location, new AllWhoSee());
        return new PlayerModel(group, location);
    }
}
