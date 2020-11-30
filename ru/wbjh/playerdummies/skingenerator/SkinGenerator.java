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
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.callbacks.SkinGeneratorCallback;
import ru.wbjh.playerdummies.objects.SkinPartInfo;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

public class SkinGenerator {
  public static Executor requestExecutor = Executors.newSingleThreadExecutor();
  
  public static void generatePart(String name, String skinUrl, String limbName, boolean fix_skin, SkinGeneratorCallback callback) {
    Bukkit.getLogger().info("Fixing skin part: " + skinUrl);
    try {
      BufferedImage img = ImageIO.read(new URL(skinUrl));
      generatePart(name, img, limbName, fix_skin, callback);
    } catch (IOException e) {
      e.printStackTrace();
    } 
  }
  
  private static void generatePart(String name, BufferedImage img, String limbName, boolean fix_skin, SkinGeneratorCallback callback) {
    int width, height, depth;
    FileConfiguration fileConfiguration = Main.configManager.get("skins", name);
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
    Main.configManager.save("skins", name, fileConfiguration);
    callback.part(limbName);
  }
  
  public static void generateSkinFile(String name, String skinUrl, SkinGeneratorCallback callback) {
    String nameTmp = "tmp-" + name;
    requestExecutor.execute(() -> {
          if (skinUrl.startsWith("http://textures.minecraft.net/texture/")) {
            String skin_data = DataConverter.urlToData(skinUrl);
            ArrayList<FileConfiguration> fc_list = Main.configManager.getList("skins");
            for (FileConfiguration fileConfiguration1 : fc_list) {
              if (skin_data.equals(fileConfiguration1.getString("original"))) {
                Main.configManager.save("skins", nameTmp, fileConfiguration1);
                callback.done();
                return;
              } 
            } 
            FileConfiguration fileConfiguration = Main.configManager.get("skins", nameTmp);
            fileConfiguration.set("original", skin_data);
            Main.configManager.save("skins", nameTmp, fileConfiguration);
          } 
          Bukkit.getLogger().info("Generating skin: " + skinUrl);
          BufferedImage img = null;
          try {
            img = ImageIO.read(new URL(skinUrl));
          } catch (IOException e) {
            Main.configManager.delete("skins", nameTmp);
            e.printStackTrace();
            return;
          } 
          generatePart(nameTmp, img, "body", false, callback);
          generatePart(nameTmp, img, "leftLeg", false, callback);
          generatePart(nameTmp, img, "rightLeg", false, callback);
          generatePart(nameTmp, img, "leftArm", false, callback);
          generatePart(nameTmp, img, "rightArm", false, callback);
          FileConfiguration fc = Main.configManager.get("skins", nameTmp);
          if (fc.get("body") != null && fc.get("leftLeg") != null && fc.get("rightLeg") != null && fc.get("leftArm") != null && fc.get("rightArm") != null)
            Main.configManager.save("skins", name, fc); 
          Main.configManager.delete("skins", nameTmp);
          callback.done();
        });
  }
  
  public static void loadSkin(String name, Dummy dummy) {
    loadSkin(name, dummy, null);
  }
  
  public static void loadSkin(String name, Dummy dummy, String customHead) {
    String headTexture;
    FileConfiguration fileConfiguration = Main.configManager.get("skins", name);
    if (customHead == null) {
      headTexture = fileConfiguration.getString(String.format("original", new Object[0]));
    } else {
      headTexture = customHead;
    } 
    dummy.head.setTexture(DataConverter.dataToTexture(headTexture));
    for (int w = 0; w < 2; w++) {
      for (int i = 0; i < 3; i++) {
        String texture = fileConfiguration.getString(String.format("body.%d.%d.%d", new Object[] { Integer.valueOf(w), Integer.valueOf(i), Integer.valueOf(0) }));
        dummy.body.miniSkulls[w][i][0].setTexture(DataConverter.dataToTexture(texture));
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
