package ru.melonhell.animatronics2.bukkit.debug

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
import ru.melonhell.animatronics2.core.models.char.CharModel
import ru.melonhell.animatronics2.core.models.char.CharModelFactory
import ru.melonhell.animatronics2.core.scene.animation.Animation
import ru.melonhell.animatronics2.core.scene.animation.reader.AnimationReaderFactory
import ru.spliterash.springspigot.listener.SpigotListener
import java.util.*
import javax.annotation.PreDestroy

@SpigotListener
class DebugSheeet(
    private val javaPlugin: JavaPlugin,
    private val charModelFactory: CharModelFactory,
    private val animationReaderFactory: AnimationReaderFactory
) : Listener {
    var debugModel: CharModel? = null
    var debugerUUID: UUID? = null
    var debugTask: BukkitTask? = null

    @EventHandler
    fun onMove(event: PlayerMoveEvent) {
        if (event.player.uniqueId != debugerUUID) return
        val model = debugModel ?: return
        model.location = event.to.absolutePosRotWithNoPitch()
    }

    fun debugStart(player: Player) {
        if (debugerUUID != null || debugModel != null) debugStop()
        debugerUUID = player.uniqueId
        debugModel = charModelFactory.createPlayer(player.location.absolutePosRot()).apply {
            skin = player.getSkinImage()
        }
        debugTask = Bukkit.getScheduler().runTaskTimerAsynchronously(javaPlugin, Runnable {
            debugModel?.tick()
        }, 0, 1)
    }

    @PreDestroy
    fun debugStop() {
        debugModel?.remove()
        debugTask?.cancel()
        debugModel = null
        debugerUUID = null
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