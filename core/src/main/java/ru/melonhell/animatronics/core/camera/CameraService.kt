package ru.melonhell.animatronics.core.camera

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper

@Component
class CameraService(
    private val cameraFactory: CameraFactory
) {
    private val cameras: MutableMap<PlayerWrapper, Camera> = HashMap()

    fun createCamera(player: PlayerWrapper, focus: CameraFocus): Camera {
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

    fun createNoTickCamera(player: PlayerWrapper, focus: CameraFocus): Camera {
        if (cameras.containsKey(player)) throw RuntimeException("Игрок ${player.name} уже в какой-то камере")
        val camera = cameraFactory.create(this, player, focus)
        cameras[player] = camera
        return camera
    }

    fun contains(player: PlayerWrapper) = cameras.containsKey(player)

    operator fun get(player: PlayerWrapper) = cameras[player]

    fun remove(player: PlayerWrapper, exitLocation: EntityLocation? = null, onPlayerTeleported: Runnable? = null) {
        val camera = cameras[player] ?: return
        cameras.remove(player)
        if (!camera.removed) camera.remove(exitLocation, onPlayerTeleported)
    }
}