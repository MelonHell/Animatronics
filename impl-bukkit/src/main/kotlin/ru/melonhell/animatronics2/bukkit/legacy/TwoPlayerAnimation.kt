package ru.melonhell.animatronics2.bukkit.legacy

import org.bukkit.entity.Player
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.camera.CameraService
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.wrap
import ru.melonhell.animatronics2.bukkit.scene.member.PlayerSceneMemberImpl
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.transformWithNoPitch
import ru.melonhell.animatronics2.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.scene.SceneFactory
import ru.melonhell.animatronics2.core.scene.member.BotSceneMember

@Deprecated("")
@Component
class TwoPlayerAnimation(
    private val cameraService: CameraService,
    private val sceneFactory: SceneFactory,
    private val animationDataService: AnimationDataService
) {
    fun play(player1: Player, player2: Player, world: WorldWrapper, location: Transform, animName: String) {
        if (cameraService.contains(player1)) return
        if (cameraService.contains(player2)) return
        val animationData = animationDataService.getAnimationData(animName)
        val members = listOf(
            PlayerSceneMemberImpl(player1, cameraService),
            PlayerSceneMemberImpl(player2, cameraService)
        )
        sceneFactory.createScenePlayer(animationData, world, location, members, null).play()
    }

    fun play(player: Player, botSkin: String, animName: String, isActive: Boolean) {
        if (cameraService.contains(player)) return
        val animationData = animationDataService.getAnimationData(animName)
        val members = if (isActive) {
            listOf((PlayerSceneMemberImpl(player, cameraService)), BotSceneMember(botSkin))
        } else {
            listOf(BotSceneMember(botSkin), PlayerSceneMemberImpl(player, cameraService))
        }
        sceneFactory.createScenePlayer(animationData, player.world.wrap(), player.transformWithNoPitch(), members, null).play()
    }
}