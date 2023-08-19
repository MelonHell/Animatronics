package ru.melonhell.animatronics.core.scene.animation.reader

import jakarta.inject.Singleton
import ru.melonhell.animatronics.core.config.data.animation.anim.AnimConf
import ru.melonhell.animatronics.core.config.data.animation.anim.BedrockAnimConf
import ru.melonhell.animatronics.core.config.data.animation.anim.BlockBenchAnimConf
import ru.melonhell.animatronics.core.config.data.animation.anim.MineImatorConf
import ru.melonhell.animatronics.core.scene.animation.reader.bedrock.BedrockAnimationReader
import ru.melonhell.animatronics.core.scene.animation.reader.blockbench.BlockBenchAnimationReader
import ru.melonhell.animatronics.core.scene.animation.reader.mineimator.MineImatorAnimationReader
import java.io.File

@Singleton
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

//            is ColladaAnimConf -> ColladaAnimationReader(File(animationFolder, animConf.file))

            else -> throw RuntimeException("Неизвестный тип AnimationReader")
        }
    }
}