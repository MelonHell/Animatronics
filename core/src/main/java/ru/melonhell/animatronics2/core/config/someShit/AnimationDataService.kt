package ru.melonhell.animatronics2.core.config.someShit

import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.utils.tools.CoreApi
import ru.melonhell.animatronics2.core.config.ConfigService
import ru.melonhell.animatronics2.core.config.data.animation.AnimationConf
import java.io.File
import javax.annotation.PostConstruct

@Component
class AnimationDataService(
    private val configService: ConfigService,
    private val coreApi: CoreApi
) {
    var animationNames: MutableList<String> = ArrayList()

    @PostConstruct
    fun postConstruct() {
        reload()
    }

    private fun recursiveShit(dir: File, subDir: String) {
        val subDirFull = File(dir, subDir)
        if (File(subDirFull, "animation.yml").exists()) {
            animationNames.add(subDir.replace(File.separator, "."))
            return
        }
        val folders = subDirFull.listFiles { obj: File -> obj.isDirectory } ?: return
        for (folder in folders) {
            var newSubDir = subDir
            if (newSubDir.isNotEmpty()) newSubDir += File.separator
            newSubDir += folder.name
            recursiveShit(dir, newSubDir)
        }
    }

    fun getAnimationData(name: String): AnimationConf {
        val directory = File(coreApi.dataFolder, "animations/" + name.replace(".", "/"))
        return configService.loadAbsolute(File(directory, "animation.yml"), AnimationConf::class.java).apply {
            this.directory = directory
        }
    }

    fun reload() {
        animationNames = ArrayList()
        val animationsDir = File(coreApi.dataFolder, "animations")
        recursiveShit(animationsDir, "")
    }
}