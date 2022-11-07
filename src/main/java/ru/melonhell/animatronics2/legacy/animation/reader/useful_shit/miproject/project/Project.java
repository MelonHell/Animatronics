package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.project;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

import java.util.Map;

@Getter
public class Project {
    @SerializedName("video_height")
    private int videoHeight;
    @SerializedName("author")
    private String author;
    @SerializedName("video_keep_aspect_ratio")
    private boolean videoKeepAspectRatio;
    @SerializedName("name")
    private String name;
    @SerializedName("video_width")
    private int videoWidth;
    @SerializedName("description")
    private String description;
    @SerializedName("tempo")
    private int tempo;
    @SerializedName("timeline")
    private ProjectTimeline timeline;
    @SerializedName("work_camera")
    private Map<String, Object> workCamera;
}