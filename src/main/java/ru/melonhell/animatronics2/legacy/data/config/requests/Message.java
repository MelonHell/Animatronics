package ru.melonhell.animatronics2.legacy.data.config.requests;

import de.exlll.configlib.annotation.ConfigurationElement;
import lombok.Getter;

@SuppressWarnings("FieldMayBeFinal")
@Getter
@ConfigurationElement
public class Message {
    private String title = "";
    private String subtitle = "";
    private String chat = "";
}
