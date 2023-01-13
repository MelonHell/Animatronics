package ru.melonhell.animatronics2.bukkit.scene.member

import org.bukkit.Location
import org.bukkit.entity.Player
import ru.melonhell.animatronics2.bukkit.camera.CameraService
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils.getSkin
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.scene.member.PlayerSceneMember
import ru.melonhell.animatronics2.core.texture.skin.skinImage.Skin

class PlayerSceneMemberImpl(
    val player: Player,
    private val cameraService: CameraService
) : PlayerSceneMember {

    private var exitLocation: Location? = null

    override var onPlayerQuit = Runnable {}
    override var onPlayerSneak = Runnable {}
    override val skin: Skin?
        get() = player.getSkin()

    override fun canStart(): Boolean = !cameraService.contains(player)

    override fun onStart(location: AbsolutePosRot) {
        val bukkitLocation = location.bukkitLocation()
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