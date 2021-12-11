package ru.melonhell.playerdummies.animations;

import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class AnimationMember {

    @Getter
    private final Location location;
    @Getter
    private Player player = null;
    @Getter
    private String botSkinName = "Steve";

    public AnimationMember(Player player) {
        this.player = player;
        location = player.getLocation();
    }
    public AnimationMember(String skinName, Location location) {
        this.botSkinName = skinName;
        this.location = location;
    }

    public boolean isOnGround() {
        if (isPlayer()) return player.isOnGround();
        return true;
    }
    public boolean isPlayer() {
        return (player != null);
    }
}
