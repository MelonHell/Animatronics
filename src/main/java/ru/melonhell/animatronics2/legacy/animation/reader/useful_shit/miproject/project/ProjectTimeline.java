package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.project;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class ProjectTimeline {
    @SerializedName("region_end")
    private String regionEnd;
    @SerializedName("seamless_repeat")
    private boolean seamlessRepeat;
    @SerializedName("list_width")
    private int listWidth;
    @SerializedName("marker")
    private double marker;
    @SerializedName("repeat")
    private boolean repeat;
    @SerializedName("show_seconds")
    private boolean showSeconds;
    @SerializedName("zoom")
    private double zoom;
    @SerializedName("hor_scroll")
    private int horScroll;
    @SerializedName("region_start")
    private String regionStart;
}