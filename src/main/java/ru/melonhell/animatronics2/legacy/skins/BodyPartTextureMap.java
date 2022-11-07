package ru.melonhell.animatronics2.legacy.skins;

public class BodyPartTextureMap {
    static class ImgXY {
        int x;
        int y;

        ImgXY(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public boolean isNotZero() {
            return (x != 0 || y != 0);
        }

        public void add(int x, int y) {
            this.x += x;
            this.y += y;
        }
    }

    static class PartMap {
        ImgXY top;
        ImgXY bottom;
        ImgXY right;
        ImgXY front;
        ImgXY left;
        ImgXY back;

        PartMap(ImgXY top, ImgXY bottom, ImgXY right, ImgXY front, ImgXY left, ImgXY back) {
            this.top = top;
            this.bottom = bottom;
            this.right = right;
            this.front = front;
            this.left = left;
            this.back = back;
        }

        public void add(int x, int y) {
            if (top.isNotZero()) top.add(x, y);
            if (bottom.isNotZero()) bottom.add(x, y);
            if (right.isNotZero()) right.add(x, y);
            if (front.isNotZero()) front.add(x, y);
            if (left.isNotZero()) left.add(x, y);
            if (back.isNotZero()) back.add(x, y);
        }
    }

    PartMap main;
    PartMap overlay;

    BodyPartTextureMap(BodyPart bodyPart, int w, int h, int d) {
        this.main = generateMain(bodyPart, w, h, d);
        this.overlay = generateOverlay(bodyPart, w, h, d);
    }

    BodyPartTextureMap(PartMap main, PartMap overlay) {
        this.main = main;
        this.overlay = overlay;
    }

    private PartMap generatePartMap(int x_top, int y_top, int x_bottom, int y_bottom, int x_right, int y_right, int x_front, int y_front, int x_left, int y_left, int x_back, int y_back) {
        return new PartMap(new ImgXY(x_top, y_top), new ImgXY(x_bottom, y_bottom), new ImgXY(x_right, y_right), new ImgXY(x_front, y_front), new ImgXY(x_left, y_left), new ImgXY(x_back, y_back));
    }

    private PartMap generatePartMap(int x_long, int y_long, int x_top, int y_top, int x_bottom, int y_bottom) { // NOGI I RUKI
        return new PartMap(new ImgXY(x_top, y_top), new ImgXY(x_bottom, y_bottom), new ImgXY(x_long, y_long), new ImgXY(x_long + 4, y_long), new ImgXY(x_long + 8, y_long), new ImgXY(x_long + 12, y_long));
    }

    public PartMap generateMain(BodyPart bodyPart, int w, int h, int d) {
        switch (bodyPart) {
            case HEAD:
                return generatePartMap((8 + w * 4) * h, (d * 4) * h, (16 + w * 4) * (1 - h), (d * 4) * (1 - h), (d * 4) * (1 - w), (12 - h * 4) * (1 - w), (8 + w * 4) * d, (12 - h * 4) * d, (20 - d * 4) * w, (12 - h * 4) * w, (28 - w * 4) * (1 - d), (12 - h * 4) * (1 - d));
            case BODY:
                return generatePartMap(20 + w * 4, h == 2 ? 16 : 24, 28 + w * 4, h == 0 ? 16 : 24, 16 * (1 - w), (28 - h * 4) * (1 - w), 20 + w * 4, 28 - h * 4, 28 * w, (28 - h * 4) * w, 36 - w * 4, 28 - h * 4);
            case LEFT_LEG:
                return generatePartMap(16, 60 - h * 4, 20, h == 2 ? 48 : 56, h == 0 ? 24 : 20, h == 0 ? 48 : 56);
            case RIGHT_LEG:
                return generatePartMap(0, 28 - h * 4, 4, h == 2 ? 16 : 24, h == 0 ? 8 : 4, h == 0 ? 16 : 24);
            case LEFT_ARM:
                return generatePartMap(32, 60 - h * 4, 36, h == 2 ? 48 : 56, h == 0 ? 40 : 36, h == 0 ? 48 : 56);
            case RIGHT_ARM:
                return generatePartMap(40, 28 - h * 4, 44, h == 2 ? 16 : 24, h == 0 ? 48 : 44, h == 0 ? 16 : 24);
        }
        return null;
    }

    public PartMap generateOverlay(BodyPart bodyPart, int w, int h, int d) {
        int add_x = 0;
        int add_y = 0;
        switch (bodyPart) {
            case HEAD:
                add_x = 32;
                break;
            case BODY:
            case RIGHT_ARM:
            case RIGHT_LEG:
                add_y = 16;
                break;
            case LEFT_LEG:
                add_x = -16;
                break;
            case LEFT_ARM:
                add_x = 16;
                break;
        }
        PartMap partMap = generateMain(bodyPart, w, h, d);
        if (partMap == null) return null;
        partMap.add(add_x, add_y);
        switch (bodyPart) {
            case BODY:
            case RIGHT_ARM:
            case RIGHT_LEG:
            case LEFT_LEG:
            case LEFT_ARM:
                if (h != 2) partMap.top = new ImgXY(0, 0);
                if (h != 0) partMap.bottom = new ImgXY(0, 0);
                break;
        }
        return partMap;
    }
}
