package ru.melonhell.animatronics2.legacy.requests;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Trigger {
    TIMEOUT(false, -1),
    SWAP_HAND(false, -1),
    SNEAK(false, -1),
//    JUMP(false, -1),
    DROP_ITEM(false, -1),
    SLOT_1(true, 0),
    SLOT_2(true, 1),
    SLOT_3(true, 2),
    SLOT_4(true, 3),
    SLOT_5(true, 4),
    SLOT_6(true, 5);

    private final boolean isNumber;
    private final int slotId;
}
