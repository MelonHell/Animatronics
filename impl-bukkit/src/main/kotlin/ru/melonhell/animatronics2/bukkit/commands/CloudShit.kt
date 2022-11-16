package ru.melonhell.animatronics2.bukkit.commands

import cloud.commandframework.annotations.AnnotationParser
import cloud.commandframework.arguments.parser.ParserParameters
import cloud.commandframework.arguments.parser.StandardParameters
import cloud.commandframework.bukkit.CloudBukkitCapabilities
import cloud.commandframework.execution.AsynchronousCommandExecutionCoordinator
import cloud.commandframework.meta.CommandMeta
import cloud.commandframework.paper.PaperCommandManager
import org.bukkit.command.CommandSender
import org.bukkit.plugin.java.JavaPlugin
import org.springframework.stereotype.Component
import java.util.function.Function


@Component
class CloudShit(
    javaPlugin: JavaPlugin,
    cloudCommands: List<CloudCommand>
) {
    private val manager: PaperCommandManager<CommandSender>
    private val annotationParser: AnnotationParser<CommandSender>

    init {
        val executionCoordinatorFunction =
            AsynchronousCommandExecutionCoordinator.newBuilder<CommandSender>().build()
        val mapperFunction: Function<CommandSender, CommandSender> = Function.identity()
        manager =
            PaperCommandManager(javaPlugin, executionCoordinatorFunction, mapperFunction, mapperFunction)
        if (manager.hasCapability(CloudBukkitCapabilities.BRIGADIER)) {
            manager.registerBrigadier();
        }
        if (manager.hasCapability(CloudBukkitCapabilities.ASYNCHRONOUS_COMPLETION)) {
            manager.registerAsynchronousCompletions()
        }

        val commandMetaFunction = Function<ParserParameters, CommandMeta> { p: ParserParameters ->
            CommandMeta
                .simple()
                .with(CommandMeta.DESCRIPTION, p.get(StandardParameters.DESCRIPTION, "No description"))
                .build()
        }

        annotationParser = AnnotationParser(manager, CommandSender::class.java, commandMetaFunction)

        cloudCommands.forEach { annotationParser.parse(it) }
    }
}