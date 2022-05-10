package ru.melonhell.animatronics.animation.reader.useful_shit.miproject.template;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;

@Getter
public class TemplateModelState {
    @SerializedName("variant")
    private String variant;
}