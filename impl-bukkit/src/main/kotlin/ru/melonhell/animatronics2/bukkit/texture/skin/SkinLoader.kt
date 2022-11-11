package ru.melonhell.animatronics2.bukkit.texture.skin

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.animation.member.IHumanAnimationMember
import ru.melonhell.animatronics2.bukkit.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.bukkit.models.player.PlayerModel
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils.getSkin

@Component
class SkinLoader {
    fun loadSkin(playerModel: PlayerModel, animationMember: IHumanAnimationMember?) {
        if (animationMember is PlayerAnimationMember) {
            animationMember.player.getSkin()?.let {
                playerModel.setSkin(it)
            }
        }
    }
}