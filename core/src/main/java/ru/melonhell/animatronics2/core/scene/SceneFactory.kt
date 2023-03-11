package ru.melonhell.animatronics2.core.scene

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.models.char.CharModel
import ru.melonhell.animatronics2.core.models.char.CharModelService
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReaderFactory
import ru.melonhell.animatronics2.core.scene.member.HumanSceneMember
import ru.melonhell.animatronics2.core.scene.member.PlayerSceneMember
import ru.melonhell.animatronics2.core.scene.member.SceneMember
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayerFactory
import ru.melonhell.animatronics2.core.utils.tools.LocationUtils
import java.util.function.Consumer

@Component
class SceneFactory(
    private val charModelService: CharModelService,
    private val animationReaderFactory: AnimationReaderFactory,
    private val soundPlayerFactory: SoundPlayerFactory,
    private val locationUtils: LocationUtils
) {
    fun createScenePlayer(
        animationConf: AnimationConf,
        world: WorldWrapper,
        location: Transform,
        members: List<SceneMember>,
        customDuration: Int? = null
    ): ScenePlayer {
        val newLocation = locationUtils.getGroundLocation(world, location)
        val models: MutableList<CharModel> = ArrayList()
        for (member in members) {
            if (member is HumanSceneMember) {
                val playerModel = charModelService.createPlayer(world, newLocation)
                playerModel.skin = member.skin
                models.add(playerModel)
            } else {
                throw RuntimeException("Этот мембер ещё не реализован")
            }
        }
        val scenePlayer = ScenePlayer(animationConf, models, world, newLocation, animationReaderFactory, soundPlayerFactory)
        for (member in members) {
            if (member is PlayerSceneMember) {
                member.onPlayerSneak = Runnable { scenePlayer.stop() }
                member.onPlayerQuit = Runnable { scenePlayer.stop() }
            }
            member.onStart(world, Transform(newLocation.position.add(Vector3D.of(0.0, 1.5, 0.0)), newLocation.rotation))
        }
        scenePlayer.callback = Runnable {
            members.forEach(Consumer { it.onStop() })
            models.forEach(Consumer { it.remove() })
        }
        scenePlayer.customDuration = customDuration
        return scenePlayer
    }
}