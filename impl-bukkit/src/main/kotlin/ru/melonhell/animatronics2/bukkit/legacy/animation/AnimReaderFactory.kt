package ru.melonhell.animatronics2.bukkit.legacy.animation

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.animation.reader.IAnimReader
import ru.melonhell.animatronics2.core.animation.reader.mineimator.MineImatorAnimReader
import ru.melonhell.animatronics2.core.config.data.animation.anim.AnimConf
import ru.melonhell.animatronics2.core.config.data.animation.anim.MineImatorConf
import java.io.File

@Component
class AnimReaderFactory {
    fun newAnimationReader(animConf: AnimConf, animationFolder: File): IAnimReader {
        return when (animConf) {
            is MineImatorConf -> MineImatorAnimReader(
                File(animationFolder, animConf.file),
                animConf.charId,
                animConf.frames,
                animConf.cycle
            )

            else -> throw RuntimeException("Неизвестный тип AnimationReader")
        }
    }
}