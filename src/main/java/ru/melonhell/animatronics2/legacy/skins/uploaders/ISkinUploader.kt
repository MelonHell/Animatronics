package ru.melonhell.animatronics2.legacy.skins.uploaders

import com.mojang.authlib.properties.Property
import java.awt.image.BufferedImage

interface ISkinUploader {
    fun upload(img: BufferedImage?): Property?
}