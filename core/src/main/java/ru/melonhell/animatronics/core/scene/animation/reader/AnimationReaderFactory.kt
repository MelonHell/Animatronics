package ru.melonhell.animatronics.core.scene.animation.reader

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.data.animation.anim.*
import ru.melonhell.animatronics.core.scene.animation.reader.bedrock.BedrockAnimationReader
import ru.melonhell.animatronics.core.scene.animation.reader.blockbench.BlockBenchAnimationReader
import ru.melonhell.animatronics.core.scene.animation.reader.collada.ColladaAnimationReader
import ru.melonhell.animatronics.core.scene.animation.reader.mineimator.MineImatorAnimationReader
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
                animConf.animName,
                animConf.boneBinds
            )

            is BlockBenchAnimConf -> BlockBenchAnimationReader(
                File(animationFolder, animConf.file),
                animConf.animName,
                animConf.boneBinds
            )

            is ColladaAnimConf -> ColladaAnimationReader(
                File(animationFolder, animConf.file)
            )

            else -> throw RuntimeException("Неизвестный тип AnimationReader")
        }
    }
}