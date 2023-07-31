package ru.melonhell.animatronics.bukkit.legacy

import jakarta.inject.Inject
import jakarta.inject.Singleton
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.craft.wrappers.PlayerWrapper
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.scene.SceneFactory
import ru.melonhell.animatronics.core.scene.member.BotSceneMember
import ru.melonhell.animatronics.core.scene.member.PlayerSceneMemberImpl
import ru.melonhell.animatronics.core.utils.data.Transform

@Deprecated("")
@Singleton
class TwoPlayerAnimation @Inject constructor(
    private val cameraService: CameraService,
    private val sceneFactory: SceneFactory,
    private val animationDataService: AnimationDataService,
) {
    fun play(
        player1: PlayerWrapper,
        player2: PlayerWrapper,
        world: WorldWrapper,
        location: Transform,
        animName: String,
    ) {
        if (cameraService.contains(player1)) return
        if (cameraService.contains(player2)) return
        val animationData = animationDataService.getAnimationData(animName)
        val members = listOf(
            PlayerSceneMemberImpl(player1, cameraService),
            PlayerSceneMemberImpl(player2, cameraService)
        )
        sceneFactory.createScenePlayer(animationData, world, location, members, null).play()
    }

    fun play(player: PlayerWrapper, botSkin: String, animName: String, isActive: Boolean) {
        if (cameraService.contains(player)) return
        val animationData = animationDataService.getAnimationData(animName)
        val members = if (isActive) {
            listOf((PlayerSceneMemberImpl(player, cameraService)), BotSceneMember(botSkin))
        } else {
            listOf(BotSceneMember(botSkin), PlayerSceneMemberImpl(player, cameraService))
        }
        sceneFactory.createScenePlayer(
            animationData,
            player.world!!,
            player.location.transformWithNoPitch(),
            members,
            null
        ).play()
    }
}