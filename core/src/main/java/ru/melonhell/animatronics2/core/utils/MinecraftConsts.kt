package ru.melonhell.animatronics2.core.utils

import org.apache.commons.geometry.euclidean.threed.Vector3D

object MinecraftConsts {
    val pixelSize = 1.0 / 16.0

    // позиция оси руки относительно позиции стенда
    val standRightArmAxisPosition = Vector3D.of(-5.0, 22.0, 0.0).multiply(pixelSize)

    // позиция оси головы относительно позиции стенда
    val standHeadAxisPosition = Vector3D.of(0.0, 23.0, 0.0).multiply(pixelSize)
}