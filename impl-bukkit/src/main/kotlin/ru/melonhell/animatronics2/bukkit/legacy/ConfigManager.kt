package ru.melonhell.animatronics2.bukkit.legacy

import org.bukkit.configuration.file.FileConfiguration
import org.bukkit.configuration.file.YamlConfiguration
import org.bukkit.plugin.Plugin
import org.springframework.stereotype.Component
import java.io.File
import java.io.IOException
import java.util.*

@Deprecated("")
@Component
class ConfigManager(
    private val plugin: Plugin
) {
    fun getFile(folder: String?, name: String?): File {
        val file: File
        file = if (folder == null || folder == "") {
            File(plugin.dataFolder, name!!.lowercase(Locale.getDefault()) + ".yml")
        } else {
            File(
                plugin.dataFolder.toString() + File.separator + folder,
                name!!.lowercase(Locale.getDefault()) + ".yml"
            )
        }
        return file
    }

    operator fun get(folder: String?, name: String?): FileConfiguration {
        val file = getFile(folder, name)
        return YamlConfiguration.loadConfiguration(file)
    }

    fun getFolders(folder: String?): List<String> {
        val directory = File(plugin.dataFolder, folder)
        val directoryListAsFile = directory.listFiles { obj: File -> obj.isDirectory }
        val foldersInDirectory: MutableList<String> = ArrayList(directoryListAsFile.size)
        for (directoryAsFile in directoryListAsFile) {
            foldersInDirectory.add(directoryAsFile.name)
        }
        return foldersInDirectory
    }

    fun getList(folder: String): List<FileConfiguration>? {
        val path = File(plugin.dataFolder.toString() + File.separator + folder)
        val fileNames = path.list() ?: return null
        val fc_list = ArrayList<FileConfiguration>()
        for (fileName in fileNames) {
            if (fileName.endsWith(".yml")) {
                val fc = get(folder, fileName.substring(0, fileName.lastIndexOf('.')))
                fc_list.add(fc)
            }
        }
        return fc_list
    }

    fun save(folder: String?, name: String?, fc: FileConfiguration?) {
        val file = getFile(folder, name)
        try {
            fc!!.save(file)
        } catch (e: IOException) {
            e.printStackTrace()
        }
    }

    fun delete(folder: String?, name: String?) {
        val file = getFile(folder, name)
        file.delete()
    }

    fun has(folder: String?, name: String?): Boolean {
        val file = getFile(folder, name)
        return file.exists()
    }
}