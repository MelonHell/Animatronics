package ru.melonhell.animatronics2.texture.uploaders

import java.awt.image.BufferedImage
import java.util.concurrent.CompletableFuture

interface SkinUploader {
    fun upload(img: BufferedImage): CompletableFuture<String>
}
