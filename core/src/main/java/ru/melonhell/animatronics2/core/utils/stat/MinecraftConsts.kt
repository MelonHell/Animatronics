package ru.melonhell.animatronics2.core.utils.stat

import org.apache.commons.geometry.euclidean.threed.Vector3D

object MinecraftConsts {
    // позиция оси руки относительно позиции стенда
    private val standRightArmAxisPosition: Vector3D = Vector3D.of(-5.0, 22.0, 0.0).multiply(1.0 / 16.0)

    // позиция оси головы относительно позиции стенда
    private val standHeadAxisPosition: Vector3D = Vector3D.of(0.0, 23.0, 0.0).multiply(1.0 / 16.0)

    // позиция головы в правой руке при повороте [315, 225, 0] относительно стенда
    // высчитано по скрину, в векторе кол-во пикселей (1024 - размер одного блока на скрине)
    private val miniSkullMagicNumber: Vector3D = Vector3D.of(205.0, 1055.0, -435.0).multiply(1.0 / 1024)

    @JvmStatic
    @JvmOverloads
    fun getStandRightArmAxisPosition(small: Boolean = false): Vector3D {
        return if (small) standRightArmAxisPosition.multiply(0.5) else standRightArmAxisPosition
    }

    @JvmStatic
    @JvmOverloads
    fun getStandHeadAxisPosition(small: Boolean = false): Vector3D {
        return if (small) standHeadAxisPosition.multiply(0.5) else standHeadAxisPosition
    }

    @JvmStatic
    @JvmOverloads
    fun getMiniSkullMagicNumber(small: Boolean = false): Vector3D {
        return if (small) miniSkullMagicNumber.multiply(0.5) else miniSkullMagicNumber
    }
}