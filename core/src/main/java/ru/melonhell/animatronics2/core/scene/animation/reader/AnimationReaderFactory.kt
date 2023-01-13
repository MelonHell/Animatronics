package ru.melonhell.animatronics2.core.scene.animation.reader

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.animation.anim.AnimConf
import ru.melonhell.animatronics2.core.config.data.animation.anim.MineImatorConf
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.MineImatorAnimReader
import java.io.File

@Component
class AnimationReaderFactory {
    fun newAnimationReader(animConf: AnimConf, animationFolder: File): AnimationReader {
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