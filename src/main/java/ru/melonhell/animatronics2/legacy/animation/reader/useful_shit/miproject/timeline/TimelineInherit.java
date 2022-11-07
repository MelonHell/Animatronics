package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class TimelineInherit {
    @SerializedName("rot_point")
    private boolean rotPoint;
    @SerializedName("select")
    private boolean select;
    @SerializedName("color")
    private boolean color;
    @SerializedName("visibility")
    private boolean visibility;
    @SerializedName("texture")
    private boolean texture;
    @SerializedName("rotation")
    private boolean rotation;
    @SerializedName("alpha")
    private boolean alpha;
    @SerializedName("bend")
    private boolean bend;
    @SerializedName("glow_color")
    private boolean glowColor;
    @SerializedName("scale")
    private boolean scale;
    @SerializedName("position")
    private boolean position;
}