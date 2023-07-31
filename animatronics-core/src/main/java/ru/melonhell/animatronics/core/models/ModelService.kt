package ru.melonhell.animatronics.core.models

import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.apache.commons.geometry.euclidean.threed.Vector3D
import ru.melonhell.animatronics.core.config.ConfigService
import ru.melonhell.animatronics.core.config.data.models.ModelConf
import ru.melonhell.animatronics.core.craft.tools.DataFolderProvider
import ru.melonhell.animatronics.core.craft.wrappers.WorldWrapper
import ru.melonhell.animatronics.core.models.factory.ModelFactory
import ru.melonhell.animatronics.core.utils.data.Transform
import java.io.File

@Singleton
class ModelService @Inject constructor(
    dataFolderProvider: DataFolderProvider,
    private val configService: ConfigService,
    private val factories: Set<ModelFactory<*>>,
) {
    private var parts: MutableMap<String, ModelConf> = hashMapOf()

    init {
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
                parts[id] = configService.load(file, ModelConf::class.java)
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    fun createPart(
        conf: ModelConf,
        world: WorldWrapper,
        location: Transform,
        offsetOverride: Transform? = null,
        centerOverride: Vector3D? = null,
    ): Model {
        val factory = factories.find { it.type.isInstance(conf) }
                as ModelFactory<ModelConf>?
            ?: throw RuntimeException("Фабрика для конфигурации ${conf.javaClass.name} не надена")

        return factory.create(this, conf, world, location, offsetOverride, centerOverride)
    }


    fun createPart(
        id: String,
        world: WorldWrapper,
        location: Transform,
        offsetOverride: Transform? = null,
        centerOverride: Vector3D? = null,
    ): Model {
        val conf = parts[id] ?: throw RuntimeException("Парт с id $id не наден")
        return createPart(conf, world, location, offsetOverride, centerOverride)
    }
}