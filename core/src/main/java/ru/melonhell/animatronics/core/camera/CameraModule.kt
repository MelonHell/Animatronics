package ru.melonhell.animatronics.core.camera

import com.google.inject.AbstractModule

object CameraModule : AbstractModule() {
    override fun configure() {
        bind(CameraService::class.java)
    }
}