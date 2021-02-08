package ru.wbjh.playerdummies.skingenerator;

import static ru.wbjh.playerdummies.Main.configManager;


public class Skins {

	public static boolean has(String name) {
		return configManager.has("skins", name.toLowerCase());
	}

}
