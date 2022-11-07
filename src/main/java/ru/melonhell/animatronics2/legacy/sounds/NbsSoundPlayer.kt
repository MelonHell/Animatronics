package ru.melonhell.animatronics2.legacy.sounds

import com.xxmicloxx.NoteBlockAPI.songplayer.PositionSongPlayer
import com.xxmicloxx.NoteBlockAPI.utils.NBSDecoder
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.entity.Player
import ru.spliterash.springspigot.schedule.ScheduleService
import java.io.File

class NbsSoundPlayer    //<editor-fold defaultstate="collapsed" desc="delombok">
//</editor-fold>
    (private val start: Short, private val file: File, private val scheduleService: ScheduleService) : ISoundPlayer {
    private var positionSongPlayer: PositionSongPlayer? = null

    //<editor-fold defaultstate="collapsed" desc="delombok">
    //</editor-fold>
    override fun play(location: Location, maxDuration: Int) {
        stop()
        val song = NBSDecoder.parse(file)
        positionSongPlayer = PositionSongPlayer(song)
        positionSongPlayer!!.targetLocation = location
        positionSongPlayer!!.distance = 16
        Bukkit.getOnlinePlayers().forEach { player: Player? -> positionSongPlayer!!.addPlayer(player) }
        positionSongPlayer!!.autoDestroy = true
        positionSongPlayer!!.tick = start
        positionSongPlayer!!.isPlaying = true
        if (maxDuration != 0) scheduleService.runSyncTask({ stop() }, maxDuration.toLong())
    }

    override fun stop() {
        if (positionSongPlayer != null) positionSongPlayer!!.isPlaying = false
        positionSongPlayer = null
    }

    override val isPlaying: Boolean
        get() = positionSongPlayer != null
}