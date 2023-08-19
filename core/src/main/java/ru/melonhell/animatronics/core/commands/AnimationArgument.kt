package ru.melonhell.animatronics.core.commands

import dev.rollczi.litecommands.LiteCommandsBuilder
import dev.rollczi.litecommands.argument.simple.OneArgument
import dev.rollczi.litecommands.command.LiteInvocation
import dev.rollczi.litecommands.suggestion.Suggestion
import jakarta.inject.Inject
import jakarta.inject.Singleton
import panda.std.Option
import panda.std.Result
import ru.melonhell.animatronics.core.commands.base.LiteModule
import ru.melonhell.animatronics.core.config.data.animation.AnimationConf
import ru.melonhell.animatronics.core.config.someShit.AnimationDataService

@Singleton
class AnimationArgument @Inject constructor(
    private val animationDataService: AnimationDataService
) : OneArgument<AnimationConf>, LiteModule {
    override fun parse(invocation: LiteInvocation, argument: String): Result<AnimationConf, *> {
        val animationData = animationDataService.getAnimationData(argument)
        return Option.of(animationData).toResult("null")
    }

    override fun suggest(invocation: LiteInvocation): List<Suggestion> {
        return animationDataService.animationNames.map { Suggestion.of(it) }
    }

    override fun register(builder: LiteCommandsBuilder<*>) {
        builder.argument(AnimationConf::class.java, this)
    }
}