package ru.melonhell.animatronics2.texture.skin

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.animation.member.IHumanAnimationMember
import ru.melonhell.animatronics2.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.models.player.PlayerModel
import ru.melonhell.animatronics2.utils.SkinUtils

@Component
class SkinLoader {
    fun loadSkin(playerModel: PlayerModel, animationMember: IHumanAnimationMember?) {
        if (animationMember is PlayerAnimationMember) {
            val texture: String? = SkinUtils.getSkin(animationMember.player)
            if (texture != null) {
                val skinUrl = SkinDataConverter.textureToUrl(texture)
                playerModel.setSkin(skinUrl)
            }
        }
    }
}