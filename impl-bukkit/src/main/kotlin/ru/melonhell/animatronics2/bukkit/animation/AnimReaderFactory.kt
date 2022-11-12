package ru.melonhell.animatronics2.bukkit.animation

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.types.AnimationData
import ru.melonhell.animatronics2.core.animation.reader.IAnimReader
import ru.melonhell.animatronics2.core.animation.reader.mineimator.MineImatorAnimReader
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
        throw RuntimeException("Неизвестный тип AnimationReader")
    }
}