package ru.melonhell.animatronics2.bukkit.debug

import com.destroystokyo.paper.event.server.ServerTickEndEvent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.bukkit.Bukkit
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.PlayerMoveEvent
import org.bukkit.plugin.java.JavaPlugin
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

@SpigotListener
class DebugSheeet(
    private val javaPlugin: JavaPlugin,
    private val charModelService: CharModelService,
    private val animationReaderFactory: AnimationReaderFactory,
    private val animationDataService: AnimationDataService
) : Listener {
    var debugModel: CharModel? = null
    var debuger: Player? = null
    var debugTask: BukkitTask? = null

    var currentSpeedSqr = 0.0

    val walkAnimData = animationDataService.getAnimationData("debug.walk")
    val walkAnim = Animation(animationReaderFactory.newAnimationReader(walkAnimData.animations.first(), walkAnimData.directory)).iterator()

    val runAnimData = animationDataService.getAnimationData("debug.run")
    val runAnim = Animation(animationReaderFactory.newAnimationReader(runAnimData.animations.first(), runAnimData.directory)).iterator()

    @EventHandler
    fun onMove(event: PlayerMoveEvent) {
        currentSpeedSqr = event.from.distanceSquared(event.to)
    }

    @EventHandler
    fun onTickEnd(event: ServerTickEndEvent) {
        debuger?.absolutePosRotWithNoPitch()?.let { debugModel?.location = it }
        if (currentSpeedSqr > 0.07) {
            debugModel?.poseIterator = runAnim
        } else if (currentSpeedSqr > 0.04) {
            debugModel?.poseIterator = walkAnim
        } else {
            debugModel?.resetPose()
        }

        currentSpeedSqr = 0.0

        CoroutineScope(Dispatchers.IO).launch { debugModel?.tick() }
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
        debugModel?.setAnimation(Animation(reader))
    }
}