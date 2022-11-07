package ru.melonhell.animatronics2.legacy.skins

class BodyPartTextureMap {
    class ImgXY(var x: Int, var y: Int) {
        val isNotZero: Boolean
            get() = x != 0 || y != 0

        fun add(x: Int, y: Int) {
            this.x += x
            this.y += y
        }
    }

    class PartMap(
        var top: ImgXY,
        var bottom: ImgXY,
        var right: ImgXY,
        var front: ImgXY,
        var left: ImgXY,
        var back: ImgXY
    ) {
        fun add(x: Int, y: Int) {
            if (top.isNotZero) top.add(x, y)
            if (bottom.isNotZero) bottom.add(x, y)
            if (right.isNotZero) right.add(x, y)
            if (front.isNotZero) front.add(x, y)
            if (left.isNotZero) left.add(x, y)
            if (back.isNotZero) back.add(x, y)
        }
    }

    var main: PartMap?
    var overlay: PartMap?

    internal constructor(bodyPart: BodyPart?, w: Int, h: Int, d: Int) {
        main = generateMain(bodyPart, w, h, d)
        overlay = generateOverlay(bodyPart, w, h, d)
    }

    internal constructor(main: PartMap?, overlay: PartMap?) {
        this.main = main
        this.overlay = overlay
    }

    private fun generatePartMap(
        x_top: Int,
        y_top: Int,
        x_bottom: Int,
        y_bottom: Int,
        x_right: Int,
        y_right: Int,
        x_front: Int,
        y_front: Int,
        x_left: Int,
        y_left: Int,
        x_back: Int,
        y_back: Int
    ): PartMap {
        return PartMap(
            ImgXY(x_top, y_top),
            ImgXY(x_bottom, y_bottom),
            ImgXY(x_right, y_right),
            ImgXY(x_front, y_front),
            ImgXY(x_left, y_left),
            ImgXY(x_back, y_back)
        )
    }

    private fun generatePartMap(
        x_long: Int,
        y_long: Int,
        x_top: Int,
        y_top: Int,
        x_bottom: Int,
        y_bottom: Int
    ): PartMap { // NOGI I RUKI
        return PartMap(
            ImgXY(x_top, y_top),
            ImgXY(x_bottom, y_bottom),
            ImgXY(x_long, y_long),
            ImgXY(x_long + 4, y_long),
            ImgXY(x_long + 8, y_long),
            ImgXY(x_long + 12, y_long)
        )
    }

    fun generateMain(bodyPart: BodyPart?, w: Int, h: Int, d: Int): PartMap? {
        when (bodyPart) {
            BodyPart.HEAD -> return generatePartMap(
                (8 + w * 4) * h,
                d * 4 * h,
                (16 + w * 4) * (1 - h),
                d * 4 * (1 - h),
                d * 4 * (1 - w),
                (12 - h * 4) * (1 - w),
                (8 + w * 4) * d,
                (12 - h * 4) * d,
                (20 - d * 4) * w,
                (12 - h * 4) * w,
                (28 - w * 4) * (1 - d),
                (12 - h * 4) * (1 - d)
            )

            BodyPart.BODY -> return generatePartMap(
                20 + w * 4,
                if (h == 2) 16 else 24,
                28 + w * 4,
                if (h == 0) 16 else 24,
                16 * (1 - w),
                (28 - h * 4) * (1 - w),
                20 + w * 4,
                28 - h * 4,
                28 * w,
                (28 - h * 4) * w,
                36 - w * 4,
                28 - h * 4
            )

            BodyPart.LEFT_LEG -> return generatePartMap(
                16,
                60 - h * 4,
                20,
                if (h == 2) 48 else 56,
                if (h == 0) 24 else 20,
                if (h == 0) 48 else 56
            )

            BodyPart.RIGHT_LEG -> return generatePartMap(
                0,
                28 - h * 4,
                4,
                if (h == 2) 16 else 24,
                if (h == 0) 8 else 4,
                if (h == 0) 16 else 24
            )

            BodyPart.LEFT_ARM -> return generatePartMap(
                32,
                60 - h * 4,
                36,
                if (h == 2) 48 else 56,
                if (h == 0) 40 else 36,
                if (h == 0) 48 else 56
            )

            BodyPart.RIGHT_ARM -> return generatePartMap(
                40,
                28 - h * 4,
                44,
                if (h == 2) 16 else 24,
                if (h == 0) 48 else 44,
                if (h == 0) 16 else 24
            )

            else -> {}
        }
        return null
    }

    fun generateOverlay(bodyPart: BodyPart?, w: Int, h: Int, d: Int): PartMap? {
        var add_x = 0
        var add_y = 0
        when (bodyPart) {
            BodyPart.HEAD -> add_x = 32
            BodyPart.BODY, BodyPart.RIGHT_ARM, BodyPart.RIGHT_LEG -> add_y = 16
            BodyPart.LEFT_LEG -> add_x = -16
            BodyPart.LEFT_ARM -> add_x = 16
            else -> {}
        }
        val partMap = generateMain(bodyPart, w, h, d) ?: return null
        partMap.add(add_x, add_y)
        when (bodyPart) {
            BodyPart.BODY, BodyPart.RIGHT_ARM, BodyPart.RIGHT_LEG, BodyPart.LEFT_LEG, BodyPart.LEFT_ARM -> {
                if (h != 2) partMap.top = ImgXY(0, 0)
                if (h != 0) partMap.bottom = ImgXY(0, 0)
            }

            else -> {}
        }
        return partMap
    }
}