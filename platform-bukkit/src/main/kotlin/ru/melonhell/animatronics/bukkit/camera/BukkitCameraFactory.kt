package ru.melonhell.animatronics.bukkit.camera

import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.utils.unwrap
import ru.melonhell.animatronics.core.camera.Camera
import ru.melonhell.animatronics.core.camera.CameraFactory
import ru.melonhell.animatronics.core.camera.CameraFocus
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.camera.hider.Hider
import ru.melonhell.nmsentitylib.NmsEntityLib
import ru.melonhell.survival.api.SPlayer

@Singleton
class BukkitCameraFactory @Inject constructor(
    private val nmsEntityLib: NmsEntityLib,
    private val hider: Hider,
    private val javaPlugin: JavaPlugin,
) : CameraFactory {
    override fun create(
        cameraService: CameraService,
        player: SPlayer,
        focus: CameraFocus,
        inventoryHook: Boolean,
    ): Camera {
        return BukkitCamera(player.unwrap(), focus, nmsEntityLib, cameraService, hider, javaPlugin, inventoryHook)
    }
}