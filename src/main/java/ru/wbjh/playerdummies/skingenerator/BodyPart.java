package ru.wbjh.playerdummies.skingenerator;

import com.google.common.base.CaseFormat;

public enum BodyPart {
    HEAD(2, 2, 2), // LEGACY
    BODY(2, 3, 1),
    LEFT_LEG(1, 3, 1),
    RIGHT_LEG(1, 3, 1),
    LEFT_ARM(1, 3, 1),
    RIGHT_ARM(1, 3, 1);

    private final int width;
    private final int height;
    private final int depth;

    private BodyPart(int width, int height, int depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getDepth() {
        return depth;
    }

    public String getCamelName() {
        return CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name());
    }
}
