package ru.melonhell.animatronics.core.camera

import ru.melonhell.animatronics.core.camera.listeners.CameraDisconnectListener
import ru.melonhell.animatronics.core.camera.listeners.CameraInputListener
import ru.melonhell.animatronics.core.camera.listeners.CameraOpenInventoryListener
import ru.melonhell.animatronics.core.utils.data.EntityLocation

interface Camera {
    val removed: Boolean
    fun tick()
    fun remove(exitLocation: EntityLocation? = null, onPlayerTeleported: Runnable? = null)
    fun addInputListener(listener: CameraInputListener)
    fun addQuitListener(listener: CameraDisconnectListener)
    fun addOpenInventoryListener(listener: CameraOpenInventoryListener)
}