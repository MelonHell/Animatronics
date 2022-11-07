package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class TimelineKeyframe {
    @SerializedName("TRANSITION")
    private String transition;
    @SerializedName("ROT_X")
    private double rotX;
    @SerializedName("ROT_Y")
    private double rotY;
    @SerializedName("ROT_Z")
    private double rotZ;
    @SerializedName("BEND_ANGLE_X")
    private double bendAngleX;
    @SerializedName("BEND_ANGLE_Y")
    private double bendAngleY;
    @SerializedName("BEND_ANGLE_Z")
    private double bendAngleZ;
    @SerializedName("POS_X")
    private double posX;
    @SerializedName("POS_Y")
    private double posY;
    @SerializedName("POS_Z")
    private double posZ;
}