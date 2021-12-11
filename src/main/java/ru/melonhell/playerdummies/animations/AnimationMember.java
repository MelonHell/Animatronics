package ru.melonhell.playerdummies.animations;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class AnimationMember {

    @Getter
    Location location;
    @Getter
    boolean isOnGround = true;
    @Getter
    Player player = null;
    @Getter
    boolean isPlayer = false;
    @Getter
    String skinName = "Steve";

    public AnimationMember(Player player) {
        this.player = player;
        isPlayer = true;
        location = player.getLocation();
    }
    public AnimationMember(String skinName, Location location) {
        this.skinName = skinName;
        this.location = location;
    }
}
