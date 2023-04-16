package ru.melonhell.animatronics.bukkit.legacy

import org.bukkit.plugin.Plugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.craft.tools.SkinTools
import ru.melonhell.animatronics.core.scene.SceneFactory
import ru.melonhell.animatronics.core.scene.member.BotSceneMember
import ru.melonhell.animatronics.core.scene.member.PlayerSceneMemberImpl
import ru.melonhell.animatronics.core.utils.math.transformWithNoPitch
import ru.melonhell.uma.bukkit.internal.core.wrappers.BukkitExtension.Companion.wrap
import ru.melonhell.uma.common.internal.camera.CameraService
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.wrappers.UmaPlayer
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

@Deprecated("")
@Component
class TwoPlayerAnimation(
    private val cameraService: CameraService,
    private val sceneFactory: SceneFactory,
    private val animationDataService: AnimationDataService,
    private val plugin: Plugin,
    private val skinTools: SkinTools
) {
    fun play(
        player1: UmaPlayer,
        player2: UmaPlayer,
        world: UmaWorld,
        location: Transform,
        animName: String,
    ) {
        if (cameraService.contains(player1)) return
        if (cameraService.contains(player2)) return
        val animationData = animationDataService.getAnimationData(animName)
        val members = listOf(
            PlayerSceneMemberImpl(player1, cameraService, plugin.wrap(), skinTools),
            PlayerSceneMemberImpl(player2, cameraService, plugin.wrap(), skinTools)
        )
        sceneFactory.createScenePlayer(animationData, world, location, members, null).play()
    }

    fun play(player: UmaPlayer, botSkin: String, animName: String, isActive: Boolean) {
        if (cameraService.contains(player)) return
        val animationData = animationDataService.getAnimationData(animName)
        val members = if (isActive) {
            listOf((PlayerSceneMemberImpl(player, cameraService, plugin.wrap(), skinTools)), BotSceneMember(botSkin))
        } else {
            listOf(BotSceneMember(botSkin), PlayerSceneMemberImpl(player, cameraService, plugin.wrap(), skinTools))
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