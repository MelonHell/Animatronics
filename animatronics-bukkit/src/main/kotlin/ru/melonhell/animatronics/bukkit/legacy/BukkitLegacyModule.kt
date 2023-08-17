package ru.melonhell.animatronics.bukkit.legacy

import com.google.inject.AbstractModule
import com.google.inject.multibindings.Multibinder
import org.bukkit.event.Listener
import ru.melonhell.animatronics.bukkit.legacy.randomshit.EventPacketListener
import ru.melonhell.animatronics.bukkit.legacy.requests.AnimationRequestSender
import ru.melonhell.animatronics.bukkit.legacy.requests.KeyListener
import ru.melonhell.animatronics.bukkit.legacy.requests.KeyRequest

object BukkitLegacyModule : AbstractModule() {
    override fun configure() {
        bind(TwoPlayerAnimation::class.java)
        bind(CooldownUtils::class.java)
        bind(AnimationRequestSender::class.java)
        bind(KeyRequest::class.java)
        bind(EventPacketListener::class.java).asEagerSingleton()
        Multibinder.newSetBinder(binder(), Listener::class.java).apply {
            addBinding().to(KeyListener::class.java)
        }
    }
}