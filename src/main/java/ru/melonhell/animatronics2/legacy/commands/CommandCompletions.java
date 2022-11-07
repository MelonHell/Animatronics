package ru.melonhell.animatronics2.legacy.commands;

import co.aikar.commands.PaperCommandManager;
import com.google.common.collect.ImmutableList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.data.config.RequestMessagesConfig;
import ru.melonhell.animatronics2.legacy.data.folder.AnimationDataGetter;

import javax.annotation.PostConstruct;

@Component
@RequiredArgsConstructor
public class CommandCompletions {
    private final PaperCommandManager paperCommandManager;

    private final RequestMessagesConfig requestMessagesConfig;
    private final AnimationDataGetter animationDataGetter;

    @PostConstruct
    private void init() {
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("animation", context -> animationDataGetter.getAnimationNames());
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("boolean", context -> ImmutableList.of("true", "false"));
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("request_message", context -> requestMessagesConfig.getRequestMessagesMap().keySet());
        paperCommandManager.getCommandCompletions().registerAsyncCompletion("paramname", context -> ImmutableList.of("addbot", "addplayer", "setduration"));
    }
}
