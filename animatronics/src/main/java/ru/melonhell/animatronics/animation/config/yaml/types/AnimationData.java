package ru.melonhell.animatronics.animation.config.yaml.types;

import de.exlll.configlib.annotation.ConfigurationElement;
import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("FieldMayBeFinal")
@Getter
@ConfigurationElement
public class AnimationData {
    private String type = "";
    private Map<String, Object> args = new HashMap<>();
}
