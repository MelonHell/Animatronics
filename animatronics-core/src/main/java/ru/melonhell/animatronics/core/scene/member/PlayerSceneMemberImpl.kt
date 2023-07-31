package ru.melonhell.animatronics.core.scene.member

import ru.melonhell.animatronics.core.craft.tools.SkinTools
import ru.melonhell.skinlib.skinImage.SkinImage
import ru.melonhell.skinlib.skinImage.impl.PropertySkinImage
import ru.melonhell.uma.common.internal.camera.CameraFocus
import ru.melonhell.uma.common.internal.camera.CameraService
import ru.melonhell.uma.common.internal.camera.CameraSettings
import ru.melonhell.uma.common.internal.camera.listeners.CameraDisconnectListener
import ru.melonhell.uma.common.internal.camera.listeners.CameraInputListener
import ru.melonhell.uma.common.internal.core.utilts.data.craft.EntityLocation
import ru.melonhell.uma.common.internal.core.utilts.data.craft.Look
import ru.melonhell.uma.common.internal.core.utilts.data.craft.SteerInput
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaExtension
import ru.melonhell.uma.common.internal.core.wrappers.UmaPlayer
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld

class PlayerSceneMemberImpl(
    val player: UmaPlayer,
    private val cameraService: CameraService,
    private val extension: UmaExtension,
    private val skinTools: SkinTools
) : PlayerSceneMember {

    private var exitLocation: EntityLocation? = null

    override var onPlayerQuit = Runnable {}
    override var onPlayerSneak = Runnable {}
    override val skin: SkinImage?
        get() = skinTools.getSkinProperty(player)?.let { PropertySkinImage(it) }

    override fun canStart(): Boolean = !cameraService.contains(player)

    override fun onStart(world: UmaWorld, location: Transform) {
        exitLocation = EntityLocation(location.position, Look())
        val camera = cameraService.create(player, object : CameraFocus {
            override val world: UmaWorld get() = world
            override val position: Vector3D get() = Vector3D(location.position.x, location.position.y, location.position.z)
        }, CameraSettings(zoomEnabled = true, handleOpenInventory = true), extension)
        camera.addListener(object : CameraInputListener, CameraDisconnectListener {
            override fun onDisconnect() {
                onPlayerQuit.run()
            }

            override fun onInput(input: SteerInput) {
                if (input.isSneak) onPlayerSneak.run()
            }
        })
    }

    override fun onStop() {

        val umaExitLocation = exitLocation?.let {  EntityLocation(
            Vector3D(it.position.x, it.position.y, it.position.z),
            Look(it.look.yaw, it.look.pitch)
        )}
        cameraService.remove(player, umaExitLocation)
    }

    override val name: String
        get() = player.name
}