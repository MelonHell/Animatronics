package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.project.Project;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.template.Template;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline.Timeline;

import java.util.List;
import java.util.Map;

@Getter
public class MiProject {
    @SerializedName("timelines")
    private List<Timeline> timelines;
    @SerializedName("background")
    private Map<String, Object> background;
    @SerializedName("templates")
    private List<Template> templates;
    @SerializedName("format")
    private int format;
    @SerializedName("project")
    private Project project;
    @SerializedName("resources")
    private List<Object> resources;
    @SerializedName("created_in")
    private String createdIn;
}