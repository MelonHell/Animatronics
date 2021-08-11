package ru.wbjh.playerdummies;

import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;
import ru.wbjh.library.objects.ConfigManager;
import ru.wbjh.playerdummies.camera.CameraManager;
import ru.wbjh.playerdummies.camera.Hider;
import ru.wbjh.playerdummies.commands.CommandGenerateSkin;
import ru.wbjh.playerdummies.commands.CommandPlayAnimation;
import ru.wbjh.playerdummies.funcs.Scheduler;
import ru.wbjh.playerdummies.skins.DataConverter;
import ru.wbjh.playerdummies.skins.SkinGenerator;
import ru.wbjh.playerdummies.skins.SkinLoader;
import ru.wbjh.playerdummies.skins.TextureGenerator;
import ru.wbjh.playerdummies.skins.uploaders.ISkinUploader;
import ru.wbjh.playerdummies.skins.uploaders.MineskinUploader;


@SuppressWarnings({"FieldCanBeLocal", "ConstantConditions"})
public class PlayerDummies extends JavaPlugin {

	private ConfigManager configManager;
	private CameraManager cameraManager;
	private SkinLoader skinLoader;
	private SkinGenerator skinGenerator;
	private DataConverter dataConverter;
	private TextureGenerator textureGenerator;
	private Hider hider;
	private Scheduler scheduler;
	private ISkinUploader skinUploader;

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
