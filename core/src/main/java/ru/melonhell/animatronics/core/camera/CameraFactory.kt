package ru.melonhell.animatronics.core.camera

import ru.melonhell.animatronics.core.craft.wrappers.PlayerWrapper

interface CameraFactory {
    fun create(cameraService: CameraService, player: PlayerWrapper, focus: CameraFocus, inventoryHook: Boolean = false): Camera
}