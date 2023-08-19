package ru.melonhell.animatronics.bukkit.scene.sounds

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.bukkit.Bukkit
import org.bukkit.SoundCategory
import org.bukkit.entity.Player
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.bukkitLocation
import ru.melonhell.animatronics.bukkit.utils.unwrap
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.survival.api.SWorld

class MinecraftSoundPlayer(
    private val sound: String,
    private val volume: Float,
    private val pitch: Float,
    private val maxDistance: Double,
) : SoundPlayer {

    private var players: List<Player>? = null
    override val isPlaying get() = players != null

    override fun play(world: SWorld, position: Vector3D, maxDuration: Int) {
        val bWorld = world.unwrap()
        val location = position.bukkitLocation(bWorld)
        val players = Bukkit.getOnlinePlayers().stream()
            .filter { it.world == bWorld }
            .filter { it.location.distanceSquared(location) < maxDistance * maxDistance }
            .toList()
        players.forEach {
            it.playSound(location, sound, SoundCategory.RECORDS, volume, pitch)
        }
        this.players = players
    }

    override fun stop() {
        players?.forEach {
            it.stopSound(sound, SoundCategory.RECORDS)
        }
        players = null
    }
}