package ru.melonhell.animatronics2.bukkit.scene.member

import org.bukkit.Location
import org.bukkit.entity.Player
import ru.melonhell.animatronics2.bukkit.camera.CameraService
import ru.melonhell.animatronics2.bukkit.utils.wrappers.BukkitWorldWrapper.Companion.unwrap
import ru.melonhell.animatronics2.bukkit.utils.stat.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics2.bukkit.utils.stat.SkinUtils.getSkinImage
import ru.melonhell.animatronics2.core.utils.data.Transform
import ru.melonhell.animatronics2.core.utils.wrappers.WorldWrapper
import ru.melonhell.animatronics2.core.scene.member.PlayerSceneMember
import ru.melonhell.skinlib.skinImage.SkinImage

class PlayerSceneMemberImpl(
    val player: Player,
    private val cameraService: CameraService
) : PlayerSceneMember {

    private var exitLocation: Location? = null

    override var onPlayerQuit = Runnable {}
    override var onPlayerSneak = Runnable {}
    override val skin: SkinImage?
        get() = player.getSkinImage()

    override fun canStart(): Boolean = !cameraService.contains(player)

    override fun onStart(world: WorldWrapper, location: Transform) {
        val bukkitLocation = location.bukkitLocation(world.unwrap())
        exitLocation = bukkitLocation
        val camera = cameraService.createCamera(player) {
            bukkitLocation
        }
        camera.addInputListener {
            if (it.isSneak) onPlayerSneak.run()
        }
        camera.addQuitListener { onPlayerQuit.run() }
    }

    override fun onStop() {
        cameraService.remove(player, exitLocation)
    }

    override val name: String
        get() = player.name
}