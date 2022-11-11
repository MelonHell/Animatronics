package ru.melonhell.animatronics2.bukkit.texture.skin.uploaders

import ru.melonhell.animatronics2.bukkit.texture.skin.SkinData
import java.awt.image.BufferedImage
import java.util.concurrent.CompletableFuture

interface SkinUploader {
    fun upload(img: BufferedImage): CompletableFuture<SkinData>
}
