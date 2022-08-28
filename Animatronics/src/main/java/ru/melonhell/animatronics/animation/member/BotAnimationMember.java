package ru.melonhell.animatronics.animation.member;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class BotAnimationMember implements IHumanAnimationMember {
    @Getter
    private final String skinName;

    @Override
    public String getName() {
        return skinName;
    }
}
