package ru.wbjh.hotcoffee.skingenerator;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import org.bukkit.configuration.file.FileConfiguration;
import org.mineskin.data.Skin;
import ru.wbjh.hotcoffee.Main;
import ru.wbjh.hotcoffee.callbacks.SkinGeneratorCallback;
import ru.wbjh.hotcoffee.configs.CustomConfig;
import ru.wbjh.hotcoffee.objects.SkinPartInfo;
import ru.wbjh.hotcoffee.objects.dummy.Dummy;

public class SkinGenerator {
  static Main plugin = (Main)Main.getPlugin(Main.class);
  
  static Executor requestExecutor = Executors.newSingleThreadExecutor();
  
  public static void generatePart(String name, String skinUrl, String limbName, boolean fix_skin) {
    requestExecutor.execute(() -> {
          try {
            FileConfiguration fileConfiguration = CustomConfig.get("skins", name);
            URL url = new URL(skinUrl);
            BufferedImage img = ImageIO.read(url);
            int width = 0;
            int height = 0;
            int depth = 0;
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
            CustomConfig.save("skins", name, fileConfiguration);
          } catch (IOException e) {
            e.printStackTrace();
          } 
        });
  }
  
  public static void generateSkinFile(String name, String skinUrl) {
    SkinGeneratorCallback callback = () -> {
      
      };
    generateSkinFile(name, skinUrl, callback);
  }
  
  public static void generateSkinFile(String name, String skinUrl, SkinGeneratorCallback callback) {
    requestExecutor.execute(() -> {
          try {
            URL url = new URL(skinUrl);
            BufferedImage img = ImageIO.read(url);
            Skin skin = MineskinCustom.generateUploadImage(img);
            FileConfiguration fileConfiguration = CustomConfig.get("skins", name);
            fileConfiguration.set("original", DataConverter.skinToData(skin));
            CustomConfig.save("skins", name, fileConfiguration);
          } catch (IOException e) {
            e.printStackTrace();
          } 
        });
    callback.part("skin", 0, 6);
    generatePart(name, skinUrl, "head", false);
    callback.part("head", 1, 6);
    generatePart(name, skinUrl, "body", false);
    callback.part("body", 2, 6);
    generatePart(name, skinUrl, "leftLeg", false);
    callback.part("leftLeg", 3, 6);
    generatePart(name, skinUrl, "rightLeg", false);
    callback.part("rightLeg", 4, 6);
    generatePart(name, skinUrl, "leftArm", false);
    callback.part("leftArm", 5, 6);
    generatePart(name, skinUrl, "rightArm", false);
    callback.part("rightArm", 6, 6);
    callback.done();
  }
  
  public static void loadSkin(String name, Dummy dummy) {
    FileConfiguration fileConfiguration = CustomConfig.get("skins", name);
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
        for (int d = 0; d < 1; d++) {
          String url = fileConfiguration.getString(String.format("body.%d.%d.%d", new Object[] { Integer.valueOf(w), Integer.valueOf(i), Integer.valueOf(d) }));
          dummy.body.miniSkulls[w][i][d].setTexture(DataConverter.dataToTexture(url));
        } 
      } 
    } 
    int h;
    for (h = 0; h < 4; h++) {
      String texture = fileConfiguration.getString(String.format("leftLeg.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf((h < 2) ? h : (h - 1)), Integer.valueOf(0) }));
      dummy.leftLeg.miniSkulls[h].setTexture(DataConverter.dataToTexture(texture));
    } 
    for (h = 0; h < 4; h++) {
      String texture = fileConfiguration.getString(String.format("rightLeg.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf((h < 2) ? h : (h - 1)), Integer.valueOf(0) }));
      dummy.rightLeg.miniSkulls[h].setTexture(DataConverter.dataToTexture(texture));
    } 
    for (h = 0; h < 4; h++) {
      String texture = fileConfiguration.getString(String.format("leftArm.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf((h < 2) ? h : (h - 1)), Integer.valueOf(0) }));
      dummy.leftArm.miniSkulls[h].setTexture(DataConverter.dataToTexture(texture));
    } 
    for (h = 0; h < 4; h++) {
      String texture = fileConfiguration.getString(String.format("rightArm.%d.%d.%d", new Object[] { Integer.valueOf(0), Integer.valueOf((h < 2) ? h : (h - 1)), Integer.valueOf(0) }));
      dummy.rightArm.miniSkulls[h].setTexture(DataConverter.dataToTexture(texture));
    } 
  }
}
