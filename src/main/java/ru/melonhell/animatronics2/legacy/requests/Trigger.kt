package ru.melonhell.animatronics2.legacy.requests

enum class Trigger //</editor-fold>
    (//<editor-fold defaultstate="collapsed" desc="delombok">
    val isNumber: Boolean, val slotId: Int
) {
    TIMEOUT(false, -1), SWAP_HAND(false, -1), SNEAK(false, -1),  //    JUMP(false, -1),
    DROP_ITEM(false, -1), SLOT_1(true, 0), SLOT_2(true, 1), SLOT_3(true, 2), SLOT_4(true, 3), SLOT_5(true, 4), SLOT_6(
        true,
        5
    );

}