package ru.melonhell.animatronics.core.camera

import ru.melonhell.animatronics.core.utils.wrappers.PlayerWrapper

interface CameraFactory {
    fun create(cameraService: CameraService, player: PlayerWrapper, focus: CameraFocus, inventoryHook: Boolean = false): Camera
}