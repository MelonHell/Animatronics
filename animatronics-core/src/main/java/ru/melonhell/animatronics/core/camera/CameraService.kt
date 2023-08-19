package ru.melonhell.animatronics.core.camera

import jakarta.inject.Inject
import jakarta.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.melonhell.animatronics.core.craft.data.EntityLocation
import ru.melonhell.survival.api.SPlayer

@Singleton
class CameraService @Inject constructor(
    private val cameraFactory: CameraFactory
) {
    private val cameras: MutableMap<SPlayer, Camera> = HashMap()

    fun createCamera(player: SPlayer, focus: CameraFocus): Camera {
        val camera = createNoTickCamera(player, focus)
        CoroutineScope(Dispatchers.IO).launch {
            while (true) {
                if (camera.removed) break
                camera.tick()
                delay(50)
            }
        }
        return camera
    }

    fun createNoTickCamera(player: SPlayer, focus: CameraFocus): Camera {
        if (cameras.containsKey(player)) throw RuntimeException("Игрок ${player.username()} уже в какой-то камере")
        val camera = cameraFactory.create(this, player, focus)
        cameras[player] = camera
        return camera
    }

    fun contains(player: SPlayer) = cameras.containsKey(player)

    operator fun get(player: SPlayer) = cameras[player]

    fun remove(player: SPlayer, exitLocation: EntityLocation? = null) {
        val camera = cameras[player] ?: return
        cameras.remove(player)
        if (!camera.removed) camera.remove(exitLocation)
    }
}