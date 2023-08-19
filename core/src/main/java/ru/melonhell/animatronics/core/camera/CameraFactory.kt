package ru.melonhell.animatronics.core.camera

import ru.melonhell.survival.api.SPlayer

interface CameraFactory {
    fun create(cameraService: CameraService, player: SPlayer, focus: CameraFocus, inventoryHook: Boolean = false): Camera
}