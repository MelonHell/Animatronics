package ru.melonhell.animatronics2.bukkit.commands

import co.aikar.commands.PaperCommandManager
import com.google.common.collect.ImmutableList
import org.springframework.stereotype.Component
import ru.melonhell.animatronics2.core.config.data.folder.AnimationDataService
import ru.melonhell.animatronics2.core.config.data.requests.RequestMessagesService
import javax.annotation.PostConstruct

@Component
class CommandCompletions(
    private val paperCommandManager: PaperCommandManager,
    private val requestMessagesConfig: RequestMessagesService,
    private val animationDataService: AnimationDataService
) {
    @PostConstruct
    private fun init() {
        paperCommandManager.commandCompletions.registerAsyncCompletion("animation") { animationDataService.animationNames }
        paperCommandManager.commandCompletions.registerAsyncCompletion("boolean") {
            ImmutableList.of(
                "true",
                "false"
            )
        }
        paperCommandManager.commandCompletions.registerAsyncCompletion("request_message") { requestMessagesConfig.requestMessageConfMap.keys }
        paperCommandManager.commandCompletions.registerAsyncCompletion("paramname") {
            ImmutableList.of(
                "addbot",
                "addplayer",
                "setduration"
            )
        }
    }
}