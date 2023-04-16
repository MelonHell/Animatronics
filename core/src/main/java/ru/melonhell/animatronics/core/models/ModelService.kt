package ru.melonhell.animatronics.core.models

import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.config.ConfigService
import ru.melonhell.animatronics.core.config.data.models.ModelConf
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import ru.melonhell.animatronics.core.models.factory.ModelFactory
import ru.melonhell.uma.common.internal.core.utilts.data.math.Transform
import ru.melonhell.uma.common.internal.core.utilts.data.math.Vector3D
import ru.melonhell.uma.common.internal.core.wrappers.UmaWorld
import java.io.File
import javax.annotation.PostConstruct

@Component
class ModelService(
    private val dataFolderProvider: DataFolderProvider,
    private val configService: ConfigService,
    private val factories: Collection<ModelFactory<*>>
) {
    private var parts: MutableMap<String, ModelConf> = hashMapOf()

    @PostConstruct
    fun init() {
        parts.clear()

        val partsFolder = File(dataFolderProvider.dataFolder, "models")
        partsFolder.mkdirs()

        recursiveShit(partsFolder)
    }

    private fun recursiveShit(dir: File, prefix: String = "") {
        dir.listFiles()?.forEach { file ->
            val id = prefix + file.nameWithoutExtension
            if (file.isDirectory) {
                recursiveShit(file, "$id.")
            } else if (file.isFile && file.extension.lowercase() == "yml") {
                parts[id] = configService.loadAbsolute(file, ModelConf::class.java)
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    fun createPart(
        conf: ModelConf,
        world: UmaWorld,
        location: Transform,
        offsetOverride: Transform? = null,
        centerOverride: Vector3D? = null
    ): Model {
        val factory = factories.find { it.type.isInstance(conf) }
                as ModelFactory<ModelConf>?
            ?: throw RuntimeException("Фабрика для конфигурации ${conf.javaClass.name} не надена")

        return factory.create(this, conf, world, location, offsetOverride, centerOverride)
    }


    fun createPart(
        id: String,
        world: UmaWorld,
        location: Transform,
        offsetOverride: Transform? = null,
        centerOverride: Vector3D? = null
    ): Model {
        val conf = parts[id] ?: throw RuntimeException("Парт с id $id не наден")
        return createPart(conf, world, location, offsetOverride, centerOverride)
    }
}