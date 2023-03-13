package ru.melonhell.animatronics.bukkit.app

import cloud.commandframework.annotations.AnnotationParser
import cloud.commandframework.arguments.parser.ParserParameters
import cloud.commandframework.arguments.parser.StandardParameters
import cloud.commandframework.bukkit.CloudBukkitCapabilities
import cloud.commandframework.execution.AsynchronousCommandExecutionCoordinator
import cloud.commandframework.meta.CommandMeta
import cloud.commandframework.paper.PaperCommandManager
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitCommandSender.Companion.unwrap
import ru.melonhell.animatronics.bukkit.utils.wrappers.BukkitCommandSender.Companion.wrap
import ru.melonhell.animatronics.core.app.CloudCommand
import ru.melonhell.animatronics.core.utils.wrappers.CommandSenderWrapper
import java.util.function.Function


@Component
class BukkitCloudCommandRegisterer(
    javaPlugin: JavaPlugin,
    cloudCommands: List<CloudCommand>
) {
    private val manager: PaperCommandManager<CommandSenderWrapper>
    private val annotationParser: AnnotationParser<CommandSenderWrapper>

    init {
        val executionCoordinatorFunction =
            AsynchronousCommandExecutionCoordinator.builder<CommandSenderWrapper>().build()
        manager = PaperCommandManager(
            javaPlugin,
            executionCoordinatorFunction,
            { it.wrap() },
            { it.unwrap() }
        )
        if (manager.hasCapability(CloudBukkitCapabilities.BRIGADIER)) manager.registerBrigadier()
        if (manager.hasCapability(CloudBukkitCapabilities.ASYNCHRONOUS_COMPLETION)) manager.registerAsynchronousCompletions()

        val commandMetaFunction = Function<ParserParameters, CommandMeta> { p: ParserParameters ->
            CommandMeta
                .simple()
                .with(CommandMeta.DESCRIPTION, p.get(StandardParameters.DESCRIPTION, "No description"))
                .build()
        }

        annotationParser = AnnotationParser(manager, CommandSenderWrapper::class.java, commandMetaFunction)

        cloudCommands.forEach { annotationParser.parse(it) }
    }
}