package ru.melonhell.animatronics2.bukkit.legacy

import org.bukkit.Location
import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.animation.AnimationFactory
import ru.melonhell.animatronics2.bukkit.animation.member.BotAnimationMember
import ru.melonhell.animatronics2.bukkit.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.bukkit.camera.CameraManager
import ru.melonhell.animatronics2.bukkit.legacy.data.folder.AnimationDataGetter

@Deprecated("")
@Component
class TwoPlayerAnimation(
    private val cameraManager: CameraManager,
    private val animationFactory: AnimationFactory,
    private val animationDataGetter: AnimationDataGetter
) {
    fun play(player1: Player, player2: Player, location: Location?, animName: String) {
        if (cameraManager.isLocked(player1)) return
        if (cameraManager.isLocked(player2)) return
        val animationBuilder = animationFactory.newAnimationBuilder(animName)
        animationBuilder.location = location
        animationBuilder.addMember(PlayerAnimationMember(player1, "steve", cameraManager))
        animationBuilder.addMember(PlayerAnimationMember(player2, "steve", cameraManager))
        animationBuilder.build().play()
    }

    fun play(player: Player, botSkin: String, animName: String, isActive: Boolean) {
        if (cameraManager.isLocked(player)) return
        val animationBuilder = animationFactory.newAnimationBuilder(animName)
        animationBuilder.location = player.location
        if (isActive) {
            animationBuilder.addMember(PlayerAnimationMember(player, "steve", cameraManager))
            animationBuilder.addMember(BotAnimationMember(botSkin))
        } else {
            animationBuilder.addMember(BotAnimationMember(botSkin))
            animationBuilder.addMember(PlayerAnimationMember(player, "steve", cameraManager))
        }
        animationBuilder.build().play()
    }
}