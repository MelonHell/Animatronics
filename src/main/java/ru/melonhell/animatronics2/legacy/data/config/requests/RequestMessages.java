package ru.melonhell.animatronics2.legacy.data.config.requests;

import de.exlll.configlib.annotation.ConfigurationElement;
import lombok.Getter;

@SuppressWarnings("FieldMayBeFinal")
@Getter
@ConfigurationElement
public class RequestMessages {
    private Message newRequest = new Message();
    private Message deny = new Message();
    private Message select = new Message();
}
