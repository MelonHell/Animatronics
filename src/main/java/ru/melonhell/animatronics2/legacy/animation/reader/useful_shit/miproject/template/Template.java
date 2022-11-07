package ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.template;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class Template {
    @SerializedName("name")
    private String name;
    @SerializedName("id")
    private String id;
    @SerializedName("type")
    private String type;
    @SerializedName("model")
    private TemplateModel model;
    @SerializedName("model_tex")
    private String modelTex;
}