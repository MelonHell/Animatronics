package ru.melonhell.animatronics.bukkit.debug

import com.destroystokyo.paper.event.server.ServerTickEndEvent
import jakarta.annotation.PreDestroy
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.entity.ArmorStand
import org.bukkit.entity.EntityType
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.entity.CreatureSpawnEvent
import org.bukkit.util.Vector
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitPlayer.Companion.wrap
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitWorld.Companion.wrap
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.apacheVector
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.wrap
import ru.melonhell.animatronics.bukkit.utils.SkinUtils.getSkinImage
import ru.melonhell.animatronics.core.camera.CameraFocus
import ru.melonhell.animatronics.core.camera.CameraService
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.models.char.CharModel
import ru.melonhell.animatronics.core.models.char.CharModelService
import ru.melonhell.animatronics.core.scene.animation.controller.PlayerAnimation
import ru.melonhell.animatronics.core.scene.animation.controller.SimpleAnimation
import ru.melonhell.animatronics.core.scene.animation.reader.AnimationReaderFactory

@Singleton
class DebugSheeet @Inject constructor(
    private val charModelService: CharModelService,
    private val animationReaderFactory: AnimationReaderFactory,
    private val animationDataService: AnimationDataService,
    private val cameraService: CameraService
) : Listener {
    var debugModel: CharModel? = null
    var debuger: Player? = null
    var huita: ArmorStand? = null

    var lastPosition: Vector3D = Vector3D.ZERO
    var lastYaw = 0f

    val playerAnim = PlayerAnimation().apply {
        walkAnimation = animationDataService.getAnimationData("debug.run").let {
            SimpleAnimation(animationReaderFactory.newAnimationReader(it.animations.first(), it.directory))
        }
    }

//    @EventHandler
//    fun onMove(event: PlayerMoveEvent) {
//        if (event.player == debuger && event.hasChangedPosition()) {
//            currentSpeed = sqrt((event.from.x - event.to.x).pow(2) + (event.from.z - event.to.z).pow(2))
//        }
//    }

    @EventHandler
    fun onTickEnd(event: ServerTickEndEvent) {
        if (debugModel == null) return

        val newPosition = huita!!.location.apacheVector()
        val currentSpeed = newPosition.distance(lastPosition)
        lastPosition = newPosition




        if (currentSpeed < 0.1) {
            playerAnim.idle()
        } else {
            playerAnim.walk(currentSpeed * 3)
            lastYaw = debuger!!.location.yaw
        }

        val location = huita!!.location
        location.yaw = lastYaw
        debugModel!!.location = location.wrap().transformWithNoPitch()
    }

    fun debugStart(player: Player) {
        huita = player.world.spawnEntity(
            player.location,
            EntityType.ARMOR_STAND,
            CreatureSpawnEvent.SpawnReason.CUSTOM
        ) {
            it as ArmorStand
            it.isInvisible = true
            it.isPersistent = false
        } as ArmorStand
        if (debuger != null || debugModel != null) debugStop()
        debuger = player
        debugModel =
            charModelService.createPlayer(player.world.wrap(), player.location.wrap().transformWithNoPitch()).apply {
                animation = playerAnim
                skin = player.getSkinImage()
            }
        val camera = cameraService.createCamera(player.wrap(), object : CameraFocus {
            override val world: WorldWrapper
                get() = player.world.wrap()
            override val position: Vector3D
                get() = debugModel?.location?.position ?: Vector3D.ZERO

        })
        camera.addInputListener {
            val model = debugModel ?: return@addInputListener
            val speed = 0.1
            var x = 0.0
            var y = 0.0
            var z = 0.0
            if (it.isForward) z += speed
            if (it.isBackward) z -= speed
            if (it.isLeft) x += speed
            if (it.isRight) x -= speed
            if (it.isJump && huita?.isOnGround == true) y += 0.5
            val rotation = player.location.wrap().transformWithNoPitch().rotation
            val velocity = rotation.apply(Vector3D.of(x, y, z))
            val oldVelocity = huita?.velocity ?: Vector()
            huita?.velocity = oldVelocity.add(velocity.bukkit())
        }
    }

    @PreDestroy
    fun debugStop() {
        debuger?.let { cameraService.remove(it.wrap()) }
        debugModel?.remove()
        huita?.remove()
        debugModel = null
        debuger = null
        huita = null
    }

    fun playAnim(animationConf: AnimationConf) {
        val reader = animationReaderFactory.newAnimationReader(
            animationConf.animations.first(),
            animationConf.directory
        )
        playerAnim.idleAnimation = SimpleAnimation(reader)
    }
}