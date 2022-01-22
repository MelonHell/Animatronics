package ru.melonhell.playerdummies;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import ru.melonhell.playerdummies.camera.CameraManager;
import ru.melonhell.playerdummies.camera.Hider;
import ru.melonhell.playerdummies.commands.CommandGenerateSkin;
import ru.melonhell.playerdummies.commands.CommandPlayAnimation;
import ru.melonhell.playerdummies.funcs.Scheduler;
import ru.melonhell.playerdummies.legacy.wbjhlib.ConfigManager;
import ru.melonhell.playerdummies.skins.DataConverter;
import ru.melonhell.playerdummies.skins.SkinGenerator;
import ru.melonhell.playerdummies.skins.SkinLoader;
import ru.melonhell.playerdummies.skins.TextureGenerator;
import ru.melonhell.playerdummies.skins.uploaders.ISkinUploader;
import ru.melonhell.playerdummies.skins.uploaders.MineskinUploader;


@SuppressWarnings({"FieldCanBeLocal", "ConstantConditions"})
public class PlayerDummies extends JavaPlugin {

    @Getter
    private static ConfigManager configManager;
    @Getter
    private static CameraManager cameraManager;
    @Getter
    private static SkinLoader skinLoader;
    @Getter
    private static SkinGenerator skinGenerator;
    @Getter
    private static DataConverter dataConverter;
    @Getter
    private static TextureGenerator textureGenerator;
    @Getter
    private static Hider hider;
    @Getter
    private static Scheduler scheduler;
    @Getter
    private static ISkinUploader skinUploader;

    @Override
    public void onEnable() {
        // Classes
        skinUploader = new MineskinUploader();
        dataConverter = new DataConverter();
        textureGenerator = new TextureGenerator();
        hider = new Hider(this);
        scheduler = new Scheduler(this);
        configManager = new ConfigManager(this);
        cameraManager = new CameraManager(this, hider);
        skinGenerator = new SkinGenerator(skinUploader, configManager, dataConverter, textureGenerator);
        skinLoader = new SkinLoader(configManager, skinGenerator, dataConverter);

        // Events
        getServer().getPluginManager().registerEvents(cameraManager, this);

        // Commands
        getCommand("generateskin").setExecutor(new CommandGenerateSkin(skinGenerator));
        getCommand("playanim").setExecutor(new CommandPlayAnimation(skinLoader, cameraManager, configManager, scheduler));
    }

    @Override
    public void onDisable() {
    }
}
