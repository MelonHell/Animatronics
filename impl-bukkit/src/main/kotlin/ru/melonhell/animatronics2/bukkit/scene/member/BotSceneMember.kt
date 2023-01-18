package ru.melonhell.animatronics2.bukkit.scene.member

import ru.melonhell.animatronics2.core.scene.member.HumanSceneMember
import ru.melonhell.skinlib.skinImage.SkinImage

class BotSceneMember(
    override val name: String
) : HumanSceneMember {
    override val skin: SkinImage?
        get() = null
}