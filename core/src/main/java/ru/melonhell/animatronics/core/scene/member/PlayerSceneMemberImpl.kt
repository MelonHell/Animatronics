package ru.melonhell.animatronics.core.scene.member

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.camera.CameraFocus
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.utils.data.EntityLocation
import ru.melonhell.animatronics.core.utils.data.Look
import ru.melonhell.animatronics.core.utils.data.Transform
import ru.melonhell.animatronics.core.utils.stat.MinecraftConsts
import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper
import ru.melonhell.animatronics.core.utils.wrappers.WorldWrapper
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.skinlib.skinImage.impl.PropertySkinImage

class PlayerSceneMemberImpl(
    override val player: PlayerWrapper,
    private val cameraService: CameraService
) : PlayerSceneMember {

    override var exitLocation: EntityLocation? = null

    override var onPlayerQuit = Runnable {}
    override var onPlayerSneak = Runnable {}
    override var onPlayerTeleported = Runnable {}
    override val skin: SkinImage get() = PropertySkinImage((player.skinProperty ?: MinecraftConsts.steveSkin))

    override fun canStart(): Boolean = !cameraService.contains(player)

    override fun onStart(world: WorldWrapper, location: Transform) {
        if (exitLocation == null) exitLocation = EntityLocation(location.position, Look())
        val camera = cameraService.createCamera(player, object : CameraFocus {
            override val world: WorldWrapper get() = world
            override val position: Vector3D get() = location.position
        })
        camera.addInputListener {
            if (it.isSneak) onPlayerSneak.run()
        }
        camera.addQuitListener { onPlayerQuit.run() }
    }

    override fun onStop() {
        cameraService.remove(player, exitLocation, onPlayerTeleported)
    }

    override val name: String
        get() = player.name
}