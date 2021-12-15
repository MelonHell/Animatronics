package ru.melonhell.playerdummies.animations;

import lombok.Getter;
import org.bukkit.entity.Player;

public class AnimationMember {
    @Getter
    private Player player = null;
    @Getter
    private String botSkinName = "Steve";

    public AnimationMember(Player player) {
        this.player = player;
    }

    public AnimationMember(String skinName) {
        this.botSkinName = skinName;
    }

    public boolean isOnGround() {
        if (isPlayer()) return player.isOnGround();
        return true;
    }

    public boolean isPlayer() {
        return (player != null);
    }
}
