package ru.melonhell.animatronics2.legacy.events;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import ru.melonhell.animatronics2.legacy.animation.AnimationPlayer;

@Getter
@RequiredArgsConstructor
public class AnimationStopEvent extends Event {
    private static final HandlerList HANDLERS = new HandlerList();

    private final AnimationPlayer animationPlayer;

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }
}
