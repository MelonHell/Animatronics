package ru.melonhell.animatronics.legacy.wbjhlib;

import lombok.RequiredArgsConstructor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Deprecated
@Component
@RequiredArgsConstructor
public class ConfigManager {

    private final Plugin plugin;

    public File getFile(String folder, String name) {
        File file;
        if (folder == null || folder.equals("")) {
            file = new File(plugin.getDataFolder(), name.toLowerCase() + ".yml");
        } else {
            file = new File(plugin.getDataFolder() + File.separator + folder, name.toLowerCase() + ".yml");
        }
        return file;
    }

    public FileConfiguration get(String folder, String name) {
        File file = getFile(folder, name);
        return YamlConfiguration.loadConfiguration(file);
    }

    public List<String> getFolders(String folder) {
        File directory = new File(plugin.getDataFolder(), folder);

        FileFilter directoryFileFilter = new FileFilter() {
            public boolean accept(File file) {
                return file.isDirectory();
            }
        };

        File[] directoryListAsFile = directory.listFiles(directoryFileFilter);
        List<String> foldersInDirectory = new ArrayList<String>(directoryListAsFile.length);
        for (File directoryAsFile : directoryListAsFile) {
            foldersInDirectory.add(directoryAsFile.getName());
        }

        return foldersInDirectory;
    }

    public List<FileConfiguration> getList(String folder) {
        File path = new File(plugin.getDataFolder() + File.separator + folder);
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
