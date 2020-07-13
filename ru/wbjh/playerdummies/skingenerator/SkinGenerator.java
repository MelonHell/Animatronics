package ru.wbjh.playerdummies.skingenerator;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.mineskin.data.Skin;
import ru.wbjh.playerdummies.callbacks.SkinGeneratorCallback;
import ru.wbjh.playerdummies.configs.CustomConfig;
import ru.wbjh.playerdummies.objects.SkinPartInfo;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

public class SkinGenerator {
  public static Executor requestExecutor = Executors.newSingleThreadExecutor();
  
  public static void generatePart(String name, String skinUrl, String limbName, boolean fix_skin, SkinGeneratorCallback callback) {
    try {
      int width, height, depth;
      FileConfiguration fileConfiguration = CustomConfig.get("skins", name.toLowerCase());
      Bukkit.getLogger().info(skinUrl);
      URL url = new URL(skinUrl);
      BufferedImage img = ImageIO.read(url);
      switch (limbName) {
        case "head":
          width = 2;
          height = 2;
          depth = 2;
          break;
        case "body":
          width = 2;
          height = 3;
          depth = 1;
          break;
        case "leftLeg":
        case "rightLeg":
        case "rightArm":
        case "leftArm":
          width = 1;
          height = 3;
          depth = 1;
          break;
        default:
          callback.partError(limbName);
          return;
      } 
      BufferedImage[][][] limbTextures = new BufferedImage[width][height][depth];
      for (int w = 0; w < width; w++) {
        for (int h = 0; h < height; h++) {
          for (int d = 0; d < depth; d++) {
            SkinPartInfo spi_head = SkinPartInfo.spiByLimbName(limbName, w, h, d, false);
            SkinPartInfo spi_hat = SkinPartInfo.spiByLimbName(limbName, w, h, d, true);
            BufferedImage gsp = TextureGenerator.generateSkinPart(img, spi_head, spi_hat, fix_skin);
            limbTextures[w][h][d] = gsp;
            Skin skin = MineskinCustom.generateUploadImage(gsp);
            if (skin == null)
              return; 
            String path = limbName + "." + w + "." + h + "." + d;
            Logger.getLogger("HotCoffee").info(path + " = " + DataConverter.skinToData(skin));
            fileConfiguration.set(path, DataConverter.skinToData(skin));
          } 
        } 
      } 
      CustomConfig.save("skins", name.toLowerCase(), fileConfiguration);
      callback.part(limbName);
    } catch (IOException e) {
      e.printStackTrace();
    } 
  }
  
  public static void generateSkinFile(String name, String skinUrl) {
    SkinGeneratorCallback callback = () -> {
      
      };
    generateSkinFile(name.toLowerCase(), skinUrl, callback);
  }
  
  public static void generateSkinFile(String name, String skinUrl, SkinGeneratorCallback callback) {
    String name_lower = name.toLowerCase();
    requestExecutor.execute(() -> {
          try {
            URL url = new URL(skinUrl);
            BufferedImage img = ImageIO.read(url);
            Skin skin = MineskinCustom.generateUploadImage(img);
            String skin_data = DataConverter.skinToData(skin);
            if (skin_data == null)
              return; 
            ArrayList<FileConfiguration> fc_list = CustomConfig.getList("skins");
            for (FileConfiguration fc : fc_list) {
              if (skin_data.equals(fc.getString("original"))) {
                CustomConfig.save("skins", name_lower, fc);
                callback.done();
                return;
              } 
            } 
            FileConfiguration fileConfiguration = CustomConfig.get("skins", name_lower);
            fileConfiguration.set("original", skin_data);
            CustomConfig.save("skins", name_lower, fileConfiguration);
          } catch (IOException e) {
            e.printStackTrace();
          } 
          generatePart(name_lower, skinUrl, "head", false, callback);
          generatePart(name_lower, skinUrl, "body", false, callback);
          generatePart(name_lower, skinUrl, "leftLeg", false, callback);
          generatePart(name_lower, skinUrl, "rightLeg", false, callback);
          generatePart(name_lower, skinUrl, "leftArm", false, callback);
          generatePart(name_lower, skinUrl, "rightArm", false, callback);
          callback.done();
        });
  }
  
  public static void loadSkin(String name, Dummy dummy) {
    FileConfiguration fileConfiguration = CustomConfig.get("skins", name.toLowerCase());
    int w;
    for (w = 0; w < 2; w++) {
      for (int i = 0; i < 2; i++) {
        for (int d = 0; d < 2; d++) {
          String url = fileConfiguration.getString(String.format("head.%d.%d.%d", new Object[] { Integer.valueOf(w), Integer.valueOf(i), Integer.valueOf(d) }));
          dummy.head.miniSkulls[w][i][d].setTexture(DataConverter.dataToTexture(url));
        } 
      } 
    } 
    for (w = 0; w < 2; w++) {
      for (int i = 0; i < 3; i++) {
        String url = fileConfiguration.getString(String.format("body.%d.%d.%d", new Object[] { Integer.valueOf(w), Integer.valueOf(i), Integer.valueOf(0) }));
        dummy.body.miniSkulls[w][i][0].setTexture(DataConverter.dataToTexture(url));
      } 
    } 
    int h;
    for (h = 0; h < 3; h++) {
      String texture = fileConfiguration.getString(String.format("leftLeg.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf(h), Integer.valueOf(0) }));
      dummy.leftLeg.miniSkulls[0][h][0].setTexture(DataConverter.dataToTexture(texture));
    } 
    for (h = 0; h < 3; h++) {
      String texture = fileConfiguration.getString(String.format("rightLeg.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf(h), Integer.valueOf(0) }));
      dummy.rightLeg.miniSkulls[0][h][0].setTexture(DataConverter.dataToTexture(texture));
    } 
    for (h = 0; h < 3; h++) {
      String texture = fileConfiguration.getString(String.format("leftArm.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf(h), Integer.valueOf(0) }));
      dummy.leftArm.miniSkulls[0][h][0].setTexture(DataConverter.dataToTexture(texture));
    } 
    for (h = 0; h < 3; h++) {
      String texture = fileConfiguration.getString(String.format("rightArm.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf(h), Integer.valueOf(0) }));
      dummy.rightArm.miniSkulls[0][h][0].setTexture(DataConverter.dataToTexture(texture));
    } 
  }
}
