package ru.melonhell.animatronics.bukkit.scene.sounds

import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder

import org.bukkit.Bukkit
import org.bukkit.entity.Player
import ru.melonhell.animatronics.bukkit.utils.BukkitConvertUtils.bukkit
import ru.melonhell.animatronics.core.scene.sound.SoundPlayer
import ru.melonhell.uma.bukkit.internal.core.wrappers.BukkitWorld.Companion.unwrap
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld
import ru.spliterash.springspigot.schedule.ScheduleService
import java.io.File

class NbsSoundPlayer(
    private val start: Short,
    private val file: File,
    private val scheduleService: ScheduleService
) : SoundPlayer {
    private var positionSongPlayer: PositionSongPlayer? = null

    override fun play(world: UmaWorld, position: Vector3D, maxDuration: Int) {
        stop()
        val song = NBSDecoder.parse(file)
        val psp = PositionSongPlayer(song)
        positionSongPlayer = psp
        psp.targetLocation = position.bukkit().toLocation(world.unwrap())
        psp.distance = 16
        Bukkit.getOnlinePlayers().forEach { player: Player? -> psp.addPlayer(player) }
        psp.autoDestroy = true
        psp.tick = start
        psp.isPlaying = true
        if (maxDuration != 0) scheduleService.runSyncTask({ stop() }, maxDuration.toLong())
    }

    override fun stop() {
        val psp = positionSongPlayer ?: return
        psp.isPlaying = false
        positionSongPlayer = null
    }

    override val isPlaying: Boolean
        get() = positionSongPlayer != null
}