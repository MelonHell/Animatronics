package ru.melonhell.animatronics2.legacy.animation.member

import org.bukkit.Location
import org.bukkit.entity.Player
import ru.melonhell.animatronics2.legacy.camera.CameraManager

class PlayerAnimationMember    //<editor-fold defaultstate="collapsed" desc="delombok">
    (val player: Player, val alternativeSkinName: String?, private val cameraManager: CameraManager) :
    IHumanAnimationMember {
    var onPlayerQuit = Runnable {}

    //</editor-fold>
    var onPlayerSneak = Runnable {}
    override fun canStart(): Boolean {
        return !cameraManager.isLocked(player)
    }

    override fun onStart(location: Location) {
        val camera = cameraManager.lock(player, location)
        camera.runOnShift = onPlayerSneak
        camera.runOnQuit = onPlayerQuit
    }

    override fun onStop() {
        cameraManager.unlock(player)
    }

    override val name: String
        get() = player.name
}