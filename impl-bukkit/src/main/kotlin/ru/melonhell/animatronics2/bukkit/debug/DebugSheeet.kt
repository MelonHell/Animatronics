package ru.melonhell.animatronics2.bukkit.debug

import com.destroystokyo.paper.event.server.ServerTickEndEvent
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerMoveEvent
import org.bukkit.scheduler.BukkitTask
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.absolutePosRot
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.absolutePosRotWithNoPitch
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils.getSkinImage
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics2.core.models.char.CharModel
import ru.melonhell.animatronics2.core.models.char.CharModelService
import ru.melonhell.animatronics2.core.scene.animation.Animation
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReaderFactory
import ru.spliterash.springspigot.listener.SpigotListener
import javax.annotation.PreDestroy
import kotlin.math.pow
import kotlin.math.sqrt

@SpigotListener
class DebugSheeet(
    private val charModelService: CharModelService,
    private val animationReaderFactory: AnimationReaderFactory,
    private val animationDataService: AnimationDataService
) : Listener {
    var debugModel: CharModel? = null
    var debuger: Player? = null
    var debugTask: BukkitTask? = null

    var currentSpeed = 0.0

    val walkAnimData = animationDataService.getAnimationData("debug.walk")
    val walkAnim =
        Animation(animationReaderFactory.newAnimationReader(walkAnimData.animations.first(), walkAnimData.directory))

    val runAnimData = animationDataService.getAnimationData("debug.run")
    val runAnim =
        Animation(animationReaderFactory.newAnimationReader(runAnimData.animations.first(), runAnimData.directory))

    @EventHandler
    fun onMove(event: PlayerMoveEvent) {
        if (event.player == debuger && event.hasChangedPosition()) {
            currentSpeed = sqrt((event.from.x - event.to.x).pow(2) + (event.from.z - event.to.z).pow(2))
        }
    }

    @EventHandler
    fun onTickEnd(event: ServerTickEndEvent) {
        debuger?.absolutePosRotWithNoPitch()?.let { debugModel?.location = it }

        if (currentSpeed < 0.1) {
            debugModel?.resetPose()
        } else {
            debugModel?.animation = runAnim
            debugModel?.animation?.speed = currentSpeed * 3
        }

        currentSpeed = 0.0
    }

    fun debugStart(player: Player) {
        if (debuger != null || debugModel != null) debugStop()
        debuger = player
        debugModel = charModelService.createPlayer(player.location.absolutePosRot()).apply {
            skin = player.getSkinImage()
        }
    }

    @PreDestroy
    fun debugStop() {
        debugModel?.remove()
        debugTask?.cancel()
        debugModel = null
        debuger = null
        debugTask = null
    }

    fun playAnim(animationConf: AnimationConf) {
        val reader = animationReaderFactory.newAnimationReader(
            animationConf.animations.first(),
            animationConf.directory
        )
        debugModel?.animation = Animation(reader)
    }
}