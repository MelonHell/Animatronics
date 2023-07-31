package ru.melonhell.animatronics.bukkit.scene

import com.google.inject.AbstractModule
import ru.melonhell.animatronics.bukkit.scene.sounds.BukkitSoundPlayerFactory
import ru.melonhell.animatronics.core.scene.sound.SoundPlayerFactory

object BukkitSceneModule : AbstractModule() {
    override fun configure() {
        bind(SoundPlayerFactory::class.java).to(BukkitSoundPlayerFactory::class.java)
    }
}