package ru.melonhell.animatronics2.core.scene.animation.reader

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.animation.anim.AnimConf
import ru.melonhell.animatronics2.core.config.data.animation.anim.BedrockAnimConf
import ru.melonhell.animatronics2.core.config.data.animation.anim.ColladaAnimConf
import ru.melonhell.animatronics2.core.config.data.animation.anim.MineImatorConf
import ru.melonhell.animatronics2.core.scene.animation.reader.bedrock.BedrockAnimationReader
import ru.melonhell.animatronics2.core.scene.animation.reader.collada.ColladaAnimationReader
import ru.melonhell.animatronics2.core.scene.animation.reader.mineimator.MineImatorAnimationReader
import java.io.File

@Component
class AnimationReaderFactory {
    fun newAnimationReader(animConf: AnimConf, animationFolder: File): AnimationReader {
        return when (animConf) {
            is MineImatorConf -> MineImatorAnimationReader(
                File(animationFolder, animConf.file),
                animConf.charId,
                animConf.frames,
                animConf.cycle
            )
            is BedrockAnimConf -> BedrockAnimationReader(
                File(animationFolder, animConf.file),
                animConf.animName
            )

            is ColladaAnimConf -> ColladaAnimationReader(
                File(animationFolder, animConf.file)
            )

            else -> throw RuntimeException("Неизвестный тип AnimationReader")
        }
    }
}