package ru.melonhell.animatronics2.parts

import org.apache.commons.io.FilenameUtils
import org.bukkit.Location
import org.bukkit.plugin.java.JavaPlugin
import org.bukkit.util.Vector
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.parts.config.BaseBodyPartConf
import ru.melonhell.animatronics2.parts.factory.IBodyPartFactory
import ru.spliterash.springspigot.json.services.YamlService
import java.io.File
import javax.annotation.PostConstruct

@Component
class PartService(
    private val plugin: JavaPlugin,
    private val yamlService: YamlService,
    private val factories: Collection<IBodyPartFactory<*>>
) {
    private var parts: MutableMap<String, BaseBodyPartConf> = hashMapOf()

    @PostConstruct
    fun init() {
        parts.clear()

        val partsFolder = File(plugin.dataFolder, "parts")
        partsFolder.mkdirs()

        for (file in partsFolder.listFiles()!!) {
            val id = FilenameUtils.removeExtension(file.name)
            val config = yamlService.load(file, BaseBodyPartConf::class.java)

            parts[id] = config;
        }
    }

    @Suppress("UNCHECKED_CAST")
    fun createPart(
        id: String,
        loc: Location,
        offset: Vector? = null,
        center: Vector? = null
    ): IBodyPart {
        val conf = parts[id] ?: throw RuntimeException("Пидорас сука паскуда мразь")
        val factory = factories.find { it.type.isInstance(conf) }
                as IBodyPartFactory<BaseBodyPartConf>?
            ?: throw RuntimeException("Забела блядь, эксепшн на эксепшене")

        return factory.create(conf, loc, offset, center)
    }
}