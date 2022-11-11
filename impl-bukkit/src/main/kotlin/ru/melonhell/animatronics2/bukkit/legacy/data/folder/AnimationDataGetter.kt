package ru.melonhell.animatronics2.bukkit.legacy.data.folder

import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.IAnimationData
import ru.melonhell.animatronics2.bukkit.legacy.data.config.animation.YamlAnimationData
import java.io.File
import javax.annotation.PostConstruct

@Component
class AnimationDataGetter(
    private val javaPlugin: JavaPlugin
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
            if (!newSubDir.isEmpty()) newSubDir += File.separator
            newSubDir += folder.name
            recursiveShit(dir, newSubDir)
        }
    }

    fun getAnimationData(name: String): IAnimationData {
        val directory = File(javaPlugin.dataFolder, "animations/" + name.replace(".", "/"))
        val yamlAnimationData = YamlAnimationData(directory, name)
        yamlAnimationData.load()
        return yamlAnimationData
    }

    fun reload() {
        animationNames = ArrayList()
        val animationsDir = File(javaPlugin.dataFolder, "animations")
        recursiveShit(animationsDir, "")
    }
}