package ru.melonhell.animatronics.api;

import lombok.experimental.UtilityClass;
import org.bukkit.Location;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.animatronics.init.AnimatronicsPlugin;
import ru.melonhell.animatronics.models.player.PlayerModel;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;
import ru.spliterash.splib.packetStand.domain.PacketStandService;
import ru.spliterash.splib.packetStand.domain.whoSee.AllWhoSee;

@UtilityClass
public class AnimatronicsAPI {
    public <T> T getService(Class<T> serviceClass) {
        return JavaPlugin.getPlugin(AnimatronicsPlugin.class).getService(serviceClass);
    }

    public PlayerModel newPlayerModel(Location location) {
        PacketStandGroup packetStandGroup = getService(PacketStandService.class).createGroup(location, new AllWhoSee());
        return new PlayerModel(packetStandGroup, location);
    }
}
