package ru.melonhell.animatronics.core.scene.member

import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.camera.CameraFocus
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.craft.data.EntityLocation
import ru.melonhell.animatronics.core.craft.data.Look
import ru.melonhell.animatronics.core.craft.data.Transform
import ru.melonhell.animatronics.core.utils.getSkinProperty
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.skinlib.skinImage.impl.PropertySkinImage
import ru.melonhell.survival.api.SPlayer
import ru.melonhell.survival.api.SWorld

class PlayerSceneMemberImpl(
    val player: SPlayer,
    private val cameraService: CameraService
) : PlayerSceneMember {

    private var exitLocation: EntityLocation? = null

    override var onPlayerQuit = Runnable {}
    override var onPlayerSneak = Runnable {}
    override val skin: SkinImage?
        get() = player.getSkinProperty()?.let { PropertySkinImage(it) }

    override fun canStart(): Boolean = !cameraService.contains(player)

    override fun onStart(world: SWorld, location: Transform) {
        exitLocation = EntityLocation(location.position, Look())
        val camera = cameraService.createCamera(player, object : CameraFocus {
            override val world: SWorld get() = world
            override val position: Vector3D get() = location.position
        })
        camera.addInputListener {
            if (it.isSneak) onPlayerSneak.run()
        }
        camera.addQuitListener { onPlayerQuit.run() }
    }

    override fun onStop() {
        cameraService.remove(player, exitLocation)
    }

    override val name: String
        get() = player.username()
}