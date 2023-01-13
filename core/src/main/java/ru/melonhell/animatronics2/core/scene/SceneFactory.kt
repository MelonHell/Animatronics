package ru.melonhell.animatronics2.core.scene

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.legacy.PlayerModel
import ru.melonhell.animatronics2.core.models.legacy.PlayerModelFactory
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReaderFactory
import ru.melonhell.animatronics2.core.scene.member.HumanSceneMember
import ru.melonhell.animatronics2.core.scene.member.PlayerSceneMember
import ru.melonhell.animatronics2.core.scene.member.SceneMember
import ru.melonhell.animatronics2.core.scene.sound.SoundPlayerFactory
import ru.melonhell.animatronics2.core.utils.LocationUtils
import java.util.function.Consumer

@Component
class SceneFactory(
    private val playerModelFactory: PlayerModelFactory,
    private val animationReaderFactory: AnimationReaderFactory,
    private val soundPlayerFactory: SoundPlayerFactory,
    private val locationUtils: LocationUtils
) {
    fun createScenePlayer(
        animationConf: AnimationConf,
        location: AbsolutePosRot,
        members: List<SceneMember>,
        customDuration: Int? = null
    ): ScenePlayer {
        val newLocation = locationUtils.getGroundLocation(location)
        val models: MutableList<PlayerModel> = ArrayList()
        for (member in members) {
            if (member is HumanSceneMember) {
                val playerModel = playerModelFactory.create(newLocation)
                playerModel.skin = member.skin
                models.add(playerModel)
            } else {
                throw RuntimeException("Этот мембер ещё не реализован")
            }
        }
        val scenePlayer = ScenePlayer(animationConf, models, newLocation, animationReaderFactory, soundPlayerFactory)
        for (member in members) {
            if (member is PlayerSceneMember) {
                member.onPlayerSneak = Runnable { scenePlayer.stop() }
                member.onPlayerQuit = Runnable { scenePlayer.stop() }
            }
            member.onStart(newLocation.copy(position = newLocation.position.add(Vector3D.of(0.0, 1.5, 0.0))))
        }
        scenePlayer.callback = Runnable {
            members.forEach(Consumer { it.onStop() })
            models.forEach(Consumer { it.remove() })
        }
        scenePlayer.customDuration = customDuration
        return scenePlayer
    }
}