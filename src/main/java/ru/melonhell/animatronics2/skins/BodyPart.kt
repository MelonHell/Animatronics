package ru.melonhell.animatronics2.skins

import com.google.common.base.CaseFormat

enum class BodyPart(
    val width: Int,
    val height: Int,
    val depth: Int
) {
    HEAD(2, 2, 2), BODY(2, 3, 1), LEFT_LEG(1, 3, 1), RIGHT_LEG(1, 3, 1), LEFT_ARM(1, 3, 1), RIGHT_ARM(1, 3, 1);

    val camelName: String
        get() = CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name)
}