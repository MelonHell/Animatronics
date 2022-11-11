package ru.melonhell.animatronics2.bukkit.commands

import co.aikar.commands.PaperCommandManager
import com.google.common.collect.ImmutableList
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.bukkit.legacy.data.config.RequestMessagesConfig
import ru.melonhell.animatronics2.bukkit.legacy.data.folder.AnimationDataGetter
import javax.annotation.PostConstruct

@Component
class CommandCompletions(
    private val paperCommandManager: PaperCommandManager,
    private val requestMessagesConfig: RequestMessagesConfig,
    private val animationDataGetter: AnimationDataGetter
) {
    @PostConstruct
    private fun init() {
        paperCommandManager.commandCompletions.registerAsyncCompletion("animation") { animationDataGetter.animationNames }
        paperCommandManager.commandCompletions.registerAsyncCompletion("boolean") {
            ImmutableList.of(
                "true",
                "false"
            )
        }
        paperCommandManager.commandCompletions.registerAsyncCompletion("request_message") { requestMessagesConfig.requestMessagesMap.keys }
        paperCommandManager.commandCompletions.registerAsyncCompletion("paramname") {
            ImmutableList.of(
                "addbot",
                "addplayer",
                "setduration"
            )
        }
    }
}