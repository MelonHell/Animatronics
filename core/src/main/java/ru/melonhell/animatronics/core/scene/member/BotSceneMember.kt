package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.skinlib.skinImage.SkinImage

class BotSceneMember(
    override val name: String
) : HumanSceneMember {
    override val skin: SkinImage?
        get() = null
}