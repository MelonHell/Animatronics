package ru.melonhell.animatronics2.core.models

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.ConfigService
import ru.melonhell.animatronics2.core.config.data.models.AliasModelConf
import ru.melonhell.animatronics2.core.config.data.models.BasePartConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.models.factory.ModelFactory
import java.io.File
import javax.annotation.PostConstruct

@Component
class ModelService(
    private val coreApi: CoreApi,
    private val configService: ConfigService,
    private val factories: Collection<ModelFactory<*>>
) {
    private var parts: MutableMap<String, BasePartConf> = hashMapOf()

    @PostConstruct
    fun init() {
        parts.clear()

        val partsFolder = File(coreApi.dataFolder, "models")
        partsFolder.mkdirs()

        for (file in partsFolder.listFiles()!!) {
            file.nameWithoutExtension
            if (file.extension != "yml") continue
            val id = file.nameWithoutExtension
            try {
                val config = configService.load(file, BasePartConf::class.java)
                if (config is AliasModelConf && config.id == null) throw RuntimeException("Какой нахуй алиас без айди?")
                parts[id] = config
            } catch (ex: Throwable) {
                coreApi.logger.warning("Ошибка при чтении $file")
                ex.printStackTrace()
            }
        }
    }

//    private fun recursiveShit(dir: File, subDir: String) {
//        val subDirFull = File(dir, subDir)
//        if (File(subDirFull, "animation.yml").exists()) {
//            animationNames.add(subDir.replace(File.separator, "."))
//            return
//        }
//        val folders = subDirFull.listFiles { obj: File -> obj.isDirectory } ?: return
//        for (folder in folders) {
//            var newSubDir = subDir
//            if (!newSubDir.isEmpty()) newSubDir += File.separator
//            newSubDir += folder.name
//            recursiveShit(dir, newSubDir)
//        }
//    }

    @Suppress("UNCHECKED_CAST")
    fun createPart(
        conf: BasePartConf,
        location: AbsolutePosRot,
        offsetOverride: PosRot? = null,
        centerOverride: Vector3D? = null
    ): Model {
        val factory = factories.find { it.type.isInstance(conf) }
                as ModelFactory<BasePartConf>?
            ?: throw RuntimeException("Фабрика для конфигурации ${conf.javaClass.name} не надена")

        return factory.create(this, conf, location, offsetOverride, centerOverride)
    }


    fun createPart(
        id: String,
        location: AbsolutePosRot,
        offsetOverride: PosRot? = null,
        centerOverride: Vector3D? = null
    ): Model {
        val conf = parts[id] ?: throw RuntimeException("Парт с id $id не наден")
        return createPart(conf, location, offsetOverride, centerOverride)
    }
}