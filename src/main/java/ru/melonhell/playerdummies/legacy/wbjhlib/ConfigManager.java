package ru.melonhell.playerdummies.legacy.wbjhlib;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

@Deprecated
public class ConfigManager {

    Plugin plugin;
    File dataFolder;

    public ConfigManager(Plugin plugin) {
        this.plugin = plugin;
        dataFolder = plugin.getDataFolder();
    }

    public File getFile(String folder, String name) {
        File file;
        if (folder == null || folder.equals("")) {
            file = new File(dataFolder, name.toLowerCase() + ".yml");
        } else {
            file = new File(dataFolder + File.separator + folder, name.toLowerCase() + ".yml");
        }
        return file;
    }

    public FileConfiguration get(String folder, String name) {
        File file = getFile(folder, name);
        return YamlConfiguration.loadConfiguration(file);
    }

    public ArrayList<FileConfiguration> getList(String folder) {
        File path = new File(dataFolder + File.separator + folder);
        String[] fileNames = path.list();
        if (fileNames == null) return null;
        ArrayList<FileConfiguration> fc_list = new ArrayList<>();
        for (String fileName : fileNames) {
            if (fileName.endsWith(".yml")) {
                FileConfiguration fc = get(folder, fileName.substring(0, fileName.lastIndexOf('.')));
                fc_list.add(fc);
            }
        }

        return fc_list;
    }

    public void save(String folder, String name, FileConfiguration fc) {
        File file = getFile(folder, name);
        try {
            fc.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void delete(String folder, String name) {
        File file = getFile(folder, name);
        //noinspection ResultOfMethodCallIgnored
        file.delete();
    }

    public boolean has(String folder, String name) {
        File file = getFile(folder, name);
        return file.exists();
    }
}
