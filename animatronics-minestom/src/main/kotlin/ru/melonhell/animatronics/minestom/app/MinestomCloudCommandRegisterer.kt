package ru.melonhell.animatronics.minestom.app

import cloud.commandframework.annotations.AnnotationParser
import cloud.commandframework.arguments.parser.ParserParameters
import cloud.commandframework.arguments.parser.StandardParameters
import cloud.commandframework.execution.AsynchronousCommandExecutionCoordinator
import cloud.commandframework.meta.CommandMeta
import cloud.commandframework.minestom.MinestomCommandManager
import jakarta.inject.Inject
import jakarta.inject.Singleton
import ru.melonhell.animatronics.core.commands.CloudCommand
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import ru.melonhell.animatronics.minestom.craft.wrappers.MinestomCommandSender.Companion.unwrap
import ru.melonhell.animatronics.minestom.craft.wrappers.MinestomCommandSender.Companion.wrap
import java.util.function.Function


@Singleton
class MinestomCloudCommandRegisterer @Inject constructor(
    commands: Set<CloudCommand>,
) {
    private val manager: MinestomCommandManager<CommandSenderWrapper>
    private val annotationParser: AnnotationParser<CommandSenderWrapper>

    init {
        val executionCoordinatorFunction =
            AsynchronousCommandExecutionCoordinator.builder<CommandSenderWrapper>().build()
        manager = MinestomCommandManager(executionCoordinatorFunction, { it.wrap() }, { it.unwrap() })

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