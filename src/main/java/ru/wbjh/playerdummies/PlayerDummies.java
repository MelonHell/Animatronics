package ru.wbjh.playerdummies;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.library.objects.ConfigManager;
import ru.wbjh.playerdummies.camera.CameraManager;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;
import ru.wbjh.playerdummies.commands.CommandPlayAnimation;
import ru.wbjh.playerdummies.skins.SkinGenerator;
import ru.wbjh.playerdummies.skins.SkinLoader;
import ru.wbjh.playerdummies.skins.uploaders.MineskinUploader;


public class PlayerDummies extends JavaPlugin {

	private static ConfigManager configManager;
	private static CameraManager cameraManager;
	private static SkinLoader skinLoader;
	private static SkinGenerator skinGenerator;

	@Override
	public void onEnable() {
		// start
		configManager = new ConfigManager(PlayerDummies.getPlugin(PlayerDummies.class));
		cameraManager = new CameraManager(this);
		skinGenerator = new SkinGenerator(new MineskinUploader(), configManager);
		skinLoader = new SkinLoader(configManager, skinGenerator);

		getServer().getPluginManager().registerEvents(cameraManager, this);

		// commands
		getCommand("generateskin").setExecutor(new CommandGenerateSkin(skinGenerator));
		getCommand("playanim").setExecutor(new CommandPlayAnimation(skinLoader, cameraManager, configManager));
	}

	@Override
	public void onDisable() {
	}
}
