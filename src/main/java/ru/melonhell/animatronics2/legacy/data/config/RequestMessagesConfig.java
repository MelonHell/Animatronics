package ru.melonhell.animatronics2.legacy.data.config;

import de.exlll.configlib.annotation.ElementType;
import de.exlll.configlib.configs.yaml.YamlConfiguration;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.data.config.requests.RequestMessages;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings({"SpringJavaInjectionPointsAutowiringInspection", "FieldMayBeFinal"})
@Getter
@Component
public class RequestMessagesConfig extends YamlConfiguration {
    public RequestMessagesConfig(JavaPlugin javaPlugin) {
        super(new File(javaPlugin.getDataFolder(), "request_messages.yml").toPath());
        load();
    }

    @ElementType(RequestMessages.class)
    private Map<String, RequestMessages> requestMessagesMap = new HashMap<>();
}
