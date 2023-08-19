package ru.melonhell.animatronics.bukkit.camera

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder
import org.bukkit.event.Listener
import ru.melonhell.animatronics.bukkit.camera.hider.ProtocolLibHider
import ru.melonhell.animatronics.core.camera.CameraFactory
import ru.melonhell.animatronics.core.camera.hider.Hider

object BukkitCameraModule : AbstractModule() {
    override fun configure() {
        Multibinder.newSetBinder(binder(), Listener::class.java).apply {
            addBinding().to(BukkitCameraListener::class.java)
        }

        bind(CameraFactory::class.java).to(BukkitCameraFactory::class.java)
        bind(Hider::class.java).to(ProtocolLibHider::class.java)
    }
}