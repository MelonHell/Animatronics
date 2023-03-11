package ru.melonhell.animatronics2.minestom.app

import cloud.commandframework.annotations.AnnotationParser
import cloud.commandframework.arguments.parser.ParserParameters
import cloud.commandframework.arguments.parser.StandardParameters
import cloud.commandframework.execution.AsynchronousCommandExecutionCoordinator
import cloud.commandframework.meta.CommandMeta
import io.github.openminigameserver.cloudminestom.MinestomCommandManager
import net.minestom.server.command.CommandSender
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.app.CloudCommand
import ru.melonhell.animatronics2.core.utils.wrappers.CommandSenderWrapper
import ru.melonhell.animatronics2.minestom.utils.wrappers.MinestomCommandSender
import java.util.function.Function


@Component
class MinestomCloudCommandRegistrator(
    cloudCommands: List<CloudCommand>
) {
    private val manager: MinestomCommandManager<CommandSenderWrapper>
    private val annotationParser: AnnotationParser<CommandSenderWrapper>

    init {
        val executionCoordinatorFunction =
            AsynchronousCommandExecutionCoordinator.builder<CommandSenderWrapper>().build()
        manager = MinestomCommandManager(
            executionCoordinatorFunction,
            { MinestomCommandSender(it) },
            { it.handle as CommandSender }
        )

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