package ru.melonhell.animatronics2.utils

import java.awt.image.BufferedImage
import java.util.concurrent.CompletableFuture
import java.util.function.Function

fun <T> CompletableFuture<T>.whenComplete(completableFuture: CompletableFuture<T>) {
    this.whenComplete { result, ex ->
        if (ex != null) completableFuture.completeExceptionally(ex)
        else completableFuture.complete(result)
    }
}

fun <T, R> CompletableFuture<T>.whenComplete(completableFuture: CompletableFuture<R>, function: Function<T, R>) {
    this.whenComplete { result, ex ->
        if (ex != null) completableFuture.completeExceptionally(ex)
        else completableFuture.complete(function.apply(result))
    }
}

fun BufferedImage.rgbHash(): Long {
    var hash = 1L
    for (w in 0 until width) {
        for (h in 0 until height) {
            hash = 31 * hash + getRGB(w, h)
        }
    }
    return hash
}