package ru.melonhell.animatronics.bukkit.app

import com.google.inject.AbstractModule
import org.bukkit.plugin.java.JavaPlugin
import ru.melonhell.animatronics.bukkit.camera.BukkitCameraModule
import ru.melonhell.animatronics.bukkit.commands.BukkitCommandsModule
import ru.melonhell.animatronics.bukkit.craft.BukkitCraftModule
import ru.melonhell.animatronics.bukkit.legacy.BukkitLegacyModule
import ru.melonhell.animatronics.bukkit.scene.BukkitSceneModule
import ru.melonhell.animatronics.core.app.AnimatronicsCoreModule


class AnimatronicsBukkitModule(
    private val plugin: AnimatronicsBukkitPlugin
) : AbstractModule() {
    override fun configure() {
        bind(JavaPlugin::class.java).toInstance(plugin)
        bind(BukkitCloudCommandRegisterer::class.java).asEagerSingleton()
        install(AnimatronicsCoreModule)
        install(NmsEntityLibModule)
        install(BukkitCommandsModule)
        install(BukkitCraftModule)
        install(BukkitLegacyModule)
        install(BukkitSceneModule)
        install(BukkitCameraModule)
    }
}