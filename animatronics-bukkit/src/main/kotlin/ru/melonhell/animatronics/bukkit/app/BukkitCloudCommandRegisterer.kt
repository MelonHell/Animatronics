package ru.melonhell.animatronics.bukkit.app

import cloud.commandframework.annotations.AnnotationParser
import cloud.commandframework.arguments.parser.ParserParameters
import cloud.commandframework.arguments.parser.StandardParameters
import cloud.commandframework.bukkit.CloudBukkitCapabilities
import cloud.commandframework.execution.AsynchronousCommandExecutionCoordinator
import cloud.commandframework.meta.CommandMeta
import cloud.commandframework.paper.PaperCommandManager
import jakarta.inject.Inject
import jakarta.inject.Singleton
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitCommandSender.Companion.unwrap
import ru.melonhell.animatronics.bukkit.craft.wrappers.BukkitCommandSender.Companion.wrap
import ru.melonhell.animatronics.core.commands.CloudCommand
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import java.util.function.Function


@Singleton
class BukkitCloudCommandRegisterer @Inject constructor(
    commands: Set<CloudCommand>,
    javaPlugin: JavaPlugin,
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

        commands.forEach {
            annotationParser.parse(it)
        }
    }
}