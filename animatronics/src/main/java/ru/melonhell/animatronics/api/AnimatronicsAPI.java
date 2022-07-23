package ru.melonhell.animatronics.api;

import lombok.experimental.UtilityClass;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.init.AnimatronicsPlugin;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.melonhell.melonpacketlib.PacketEntityGroup;
import ru.melonhell.melonpacketlib.PacketEntityService;
import ru.melonhell.melonpacketlib.playerGroup.buildIn.AllPlayersGroup;

@UtilityClass
public class AnimatronicsAPI {
    public <T> T getService(Class<T> serviceClass) {
        return JavaPlugin.getPlugin(AnimatronicsPlugin.class).getService(serviceClass);
    }

    public PlayerModel newPlayerModel(Location location) {
        PacketEntityGroup packetStandGroup = getService(PacketEntityService.class).createGroup(location, AllPlayersGroup.INSTANCE);
        return new PlayerModel(packetStandGroup, location);
    }
}
