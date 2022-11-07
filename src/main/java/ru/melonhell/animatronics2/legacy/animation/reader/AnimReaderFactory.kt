package ru.melonhell.animatronics2.legacy.animation.reader

import org.bukkit.configuration.file.FileConfiguration
import org.bukkit.configuration.file.YamlConfiguration
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.legacy.data.config.animation.types.AnimationData
import java.io.File

@Component
class AnimReaderFactory {
    fun newAnimationReader(animationData: AnimationData, animationFolder: File?): IAnimReader {
        return newAnimationReader(animationData.type, animationFolder, animationData.args)
    }


    fun newAnimationReader(type: String?, animationFolder: File?, args: Map<String, Any>): IAnimReader {
        if ("MineImator".equals(type, ignoreCase = true)) {
            val fileName = args["file"] as String
            val charId = args["char"] as String
            val frames = args["frames"] as Int
            val cycle = args["cycle"] as Boolean
            return try {
                MineImatorAnimReader(animationFolder.toString() + "/" + fileName, charId, frames, cycle)
            } catch (e: Exception) {
                throw RuntimeException(e)
            }
        }
        if ("Legacy".equals(type, ignoreCase = true)) {
            val fileName = args["file"] as String
            val frames = args["frames"] as Int
            val cycle = args["cycle"] as Boolean
            val animFc: FileConfiguration = YamlConfiguration.loadConfiguration(File(animationFolder, fileName))
            return PlayerDummiesAnimReader(animFc, frames, cycle)
        }
        throw RuntimeException("Неизвестный тип AnimationReader")
    }
}