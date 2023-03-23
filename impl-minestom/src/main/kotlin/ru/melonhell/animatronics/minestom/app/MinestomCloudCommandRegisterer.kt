package ru.melonhell.animatronics.minestom.app

import cloud.commandframework.annotations.AnnotationParser
import cloud.commandframework.arguments.parser.ParserParameters
import cloud.commandframework.arguments.parser.StandardParameters
import cloud.commandframework.execution.AsynchronousCommandExecutionCoordinator
import cloud.commandframework.meta.CommandMeta
import io.github.openminigameserver.cloudminestom.MinestomCommandManager
import org.springframework.beans.factory.config.BeanPostProcessor
import org.springframework.stereotype.Component
import ru.melonhell.animatronics.core.app.CloudCommand
import ru.melonhell.animatronics.core.craft.wrappers.CommandSenderWrapper
import ru.melonhell.animatronics.minestom.utils.wrappers.MinestomCommandSender.Companion.unwrap
import ru.melonhell.animatronics.minestom.utils.wrappers.MinestomCommandSender.Companion.wrap
import java.util.function.Function


@Component
class MinestomCloudCommandRegisterer : BeanPostProcessor {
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
    }

    override fun postProcessAfterInitialization(bean: Any, beanName: String): Any? {
        if (bean.javaClass.isAnnotationPresent(CloudCommand::class.java)) annotationParser.parse(bean)
        return bean
    }
}