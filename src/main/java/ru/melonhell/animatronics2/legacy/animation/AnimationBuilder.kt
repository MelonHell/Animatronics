package ru.melonhell.animatronics2.legacy.animation

import org.bukkit.Location
import org.bukkit.util.Vector
import ru.melonhell.animatronics2.legacy.animation.member.IAnimationMember
import ru.melonhell.animatronics2.legacy.animation.member.IHumanAnimationMember
import ru.melonhell.animatronics2.legacy.animation.member.PlayerAnimationMember
import ru.melonhell.animatronics2.legacy.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.legacy.models.Model
import ru.melonhell.animatronics2.legacy.models.player.PlayerModel
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory
import ru.melonhell.animatronics2.legacy.skins.SkinLoader
import ru.melonhell.animatronics2.legacy.utils.RayTrace
import java.util.function.Consumer

class AnimationBuilder(
    private val skinLoader: SkinLoader,
    val modelStandFactory: ModelStandFactory,
    private val animationFactory: AnimationFactory
) {
    var animationData: IAnimationData? = null
    var location: Location? = null
    var duration: Int? = null
    val members: MutableList<IAnimationMember> = ArrayList()
    fun addMember(member: IAnimationMember) {
        members.add(member)
    }

    fun build(): AnimationPlayer {
        if (animationData == null) throw RuntimeException("animationData null")
        if (location == null) throw RuntimeException("location null")
        var newLocation = location!!.clone()
        val radius: Double? = RayTrace.worldRayTraceBlocks(
            location!!, Vector(0, -1, 0), 32.0, 0.0
        )
        if (radius != null) {
            newLocation = RayTrace.getPosition(location!!, Vector(0, -1, 0), radius)
            newLocation.yaw = location!!.yaw
            newLocation.pitch = location!!.pitch
        }
        val models: MutableList<Model> = ArrayList()
        for (member in members) {
            if (member is IHumanAnimationMember) {
                val playerModel = PlayerModel(modelStandFactory, newLocation)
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