package ru.melonhell.animatronics2.bukkit.scene.member

import ru.melonhell.animatronics2.core.scene.member.HumanSceneMember
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

class BotSceneMember(
    override val name: String
) : HumanSceneMember {
    override val skin: Skin?
        get() = null
}