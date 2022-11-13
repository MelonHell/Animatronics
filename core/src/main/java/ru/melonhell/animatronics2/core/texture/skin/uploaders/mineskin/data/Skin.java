package ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Skin {

    public int id;
    public String uuid;
    public String name;
    public SkinData data;
    public long timestamp;
    @JsonProperty("private")
    public boolean isPrivate;
    public int views;
    public int accountId;
    public DelayInfo delayInfo;

    @Deprecated
    public double nextRequest;

}
