package ru.melonhell.animatronics2.bukkit.utils

import java.util.concurrent.CompletableFuture
import java.util.function.Function


object FutureUtils {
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
}