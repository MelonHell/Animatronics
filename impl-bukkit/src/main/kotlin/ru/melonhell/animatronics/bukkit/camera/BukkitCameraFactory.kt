package ru.melonhell.animatronics.bukkit.camera

import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitPlayer.Companion.unwrap
import ru.melonhell.animatronics.core.camera.Camera
import ru.melonhell.animatronics.core.camera.CameraFactory
import ru.melonhell.animatronics.core.camera.CameraFocus
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.camera.hider.Hider
import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper
import ru.melonhell.nmsentitylib.NmsEntityLib

@Component
class BukkitCameraFactory(
    private val nmsEntityLib: NmsEntityLib,
    private val hider: Hider,
    private val javaPlugin: JavaPlugin
) : CameraFactory {
    override fun create(cameraService: CameraService, player: PlayerWrapper, focus: CameraFocus, inventoryHook: Boolean): Camera {
        return BukkitCamera(player.unwrap(), focus, nmsEntityLib, cameraService, hider, javaPlugin, inventoryHook)
    }
}