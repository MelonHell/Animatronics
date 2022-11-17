package ru.melonhell.animatronics2.bukkit.legacy.animation

import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.legacy.animation.member.IAnimationMember
import ru.melonhell.animatronics2.bukkit.legacy.animation.member.IHumanAnimationMember
import ru.melonhell.animatronics2.bukkit.legacy.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.apacheVector
import ru.melonhell.animatronics2.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics2.bukkit.utils.RayTraceUtils
import ru.melonhell.animatronics2.bukkit.utils.SkinUtils.getSkin
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics2.core.minecraft.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.models.legacy.PlayerModel
import ru.melonhell.animatronics2.core.models.legacy.PlayerModelFactory
import java.util.function.Consumer

class AnimationBuilder(
    private val animationFactory: AnimationFactory,
    private val playerModelFactory: PlayerModelFactory
) {
    var animationData: AnimationConf? = null
    var location: AbsolutePosRot? = null
    var duration: Int? = null
    val members: MutableList<IAnimationMember> = ArrayList()
    fun addMember(member: IAnimationMember) {
        members.add(member)
    }

    fun build(): AnimationPlayer {
        if (animationData == null) throw RuntimeException("animationData null")
        if (location == null) throw RuntimeException("location null")
        val radius: Double? = RayTraceUtils.worldRayTraceBlocks(
            location!!.bukkitLocation(), Vector(0, -1, 0), 32.0, 0.0
        )
        val newLocation = if (radius != null) {
            val nl = RayTraceUtils.getPosition(location!!.bukkitLocation(), Vector(0, -1, 0), radius).apacheVector()
            AbsolutePosRot(location!!.world, nl, location!!.rotation)
        } else location!!
        val models: MutableList<PlayerModel> = ArrayList()
        for (member in members) {
            if (member is IHumanAnimationMember) {
                val playerModel = playerModelFactory.create(newLocation)
                if (member is PlayerAnimationMember) {
                    playerModel.skin = member.player.getSkin()
                }
                models.add(playerModel)
            } else {
                throw RuntimeException("Этот мембер ещё не реализован")
            }
        }
        val animationPlayer = animationFactory.newAnimationPlayer(animationData!!, models, newLocation)
        for (member in members) {
            if (member is PlayerAnimationMember) {
                member.onPlayerSneak = Runnable { animationPlayer.stop() }
                member.onPlayerQuit = Runnable { animationPlayer.stop() }
            }
            member.onStart(newLocation.bukkitLocation().add(0.0, 1.5, 0.0))
        }
        animationPlayer.callback = Runnable {
            members.forEach(Consumer { obj: IAnimationMember -> obj.onStop() })
            models.forEach(Consumer { obj: PlayerModel -> obj.remove() })
        }
        animationPlayer.customDuration = duration
        return animationPlayer
    }
}