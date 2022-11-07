package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.template;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class TemplateModel {
    @SerializedName("model_version")
    private int modelVersion;
    @SerializedName("name")
    private String name;
    @SerializedName("state")
    private TemplateModelState state;
}