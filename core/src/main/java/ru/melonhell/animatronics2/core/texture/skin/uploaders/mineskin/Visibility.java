package ru.melonhell.animatronics2.core.texture.skin.uploaders.mineskin;

public enum Visibility {

    PUBLIC(0),
    PRIVATE(1);

    private final int code;

    Visibility(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
