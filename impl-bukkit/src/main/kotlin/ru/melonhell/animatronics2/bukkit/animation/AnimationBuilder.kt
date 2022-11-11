package ru.melonhell.animatronics2.bukkit.animation

import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.bukkit.animation.member.IAnimationMember
import ru.melonhell.animatronics2.bukkit.animation.member.IHumanAnimationMember
import ru.melonhell.animatronics2.bukkit.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.bukkit.models.Model
import ru.melonhell.animatronics2.bukkit.models.player.PlayerModel
import ru.melonhell.animatronics2.bukkit.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.bukkit.texture.skin.SkinLoader
import ru.melonhell.animatronics2.bukkit.utils.RayTraceUtils
import java.util.function.Consumer

class AnimationBuilder(
    private val skinLoader: SkinLoader,
    private val modelStandFactory: ModelStandFactory,
    private val animationFactory: ru.melonhell.animatronics2.bukkit.animation.AnimationFactory,
) {
    var animationData: IAnimationData? = null
    var location: Location? = null
    var duration: Int? = null
    val members: MutableList<IAnimationMember> = ArrayList()
    fun addMember(member: IAnimationMember) {
        members.add(member)
    }

    fun build(): ru.melonhell.animatronics2.bukkit.animation.AnimationPlayer {
        if (animationData == null) throw RuntimeException("animationData null")
        if (location == null) throw RuntimeException("location null")
        var newLocation = location!!.clone()
        val radius: Double? = RayTraceUtils.worldRayTraceBlocks(
            location!!, Vector(0, -1, 0), 32.0, 0.0
        )
        if (radius != null) {
            newLocation = RayTraceUtils.getPosition(location!!, Vector(0, -1, 0), radius)
            newLocation.yaw = location!!.yaw
            newLocation.pitch = location!!.pitch
        }
        val models: MutableList<Model> = ArrayList()
        for (member in members) {
            if (member is IHumanAnimationMember) {
                val playerModel = PlayerModel(newLocation)
                skinLoader.loadSkin(playerModel, member)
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
            member.onStart(newLocation.clone().add(0.0, 1.5, 0.0))
        }
        animationPlayer.callback = Runnable {
            members.forEach(Consumer { obj: IAnimationMember -> obj.onStop() })
            models.forEach(Consumer { obj: Model -> obj.remove() })
        }
        animationPlayer.customDuration = duration
        return animationPlayer
    }
}