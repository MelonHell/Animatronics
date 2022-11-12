package ru.melonhell.animatronics2.core.parts

import org.apache.commons.geometry.euclidean.threed.Vector3D
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.CoreApi
import ru.melonhell.animatronics2.core.config.ConfigService
import ru.melonhell.animatronics2.core.config.data.parts.BasePartConf
import ru.melonhell.animatronics2.core.data.AbsolutePosRot
import ru.melonhell.animatronics2.core.data.PosRot
import ru.melonhell.animatronics2.core.parts.factory.PartFactory
import java.io.File
import javax.annotation.PostConstruct

@Component
class PartService(
    private val coreApi: CoreApi,
    private val configService: ConfigService,
    private val factories: Collection<PartFactory<*>>
) {
    private var parts: MutableMap<String, BasePartConf> = hashMapOf()

    @PostConstruct
    fun init() {
        parts.clear()

        val partsFolder = File(coreApi.dataFolder, "parts")
        partsFolder.mkdirs()

        for (file in partsFolder.listFiles()!!) {
            file.nameWithoutExtension
            if (file.extension != "yml") continue
            val id = file.nameWithoutExtension
            try {
                val config = configService.load(file, BasePartConf::class.java)
                parts[id] = config
            } catch (ex: Throwable) {
                coreApi.logger.warning("Ошибка при чтении $file")
                ex.printStackTrace()
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    fun createPart(
        id: String,
        loc: AbsolutePosRot,
        offset: PosRot? = null,
        center: Vector3D? = null
    ): Part {
        val conf = parts[id] ?: throw RuntimeException("Парт с id $id не наден")
        val factory = factories.find { it.type.isInstance(conf) }
                as PartFactory<BasePartConf>?
            ?: throw RuntimeException("Фабрика для парта с id $id не надена")

        return factory.create(conf, loc, offset, center)
    }
}