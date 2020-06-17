package ru.wbjh.hotcoffee.skingenerator;

import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.mineskin.SkinOptions;
import org.mineskin.data.Skin;

public class MineskinCustom {
  private static final String UPLOAD_FORMAT = "https://api.mineskin.org/generate/upload?%s";
  
  private static final String userAgent = "MineSkin-JavaClient";
  
  private static final JsonParser jsonParser = new JsonParser();
  
  private static final Gson gson = new Gson();
  
  public static Skin generateUploadImage(BufferedImage img) {
    return generateUploadImage(img, SkinOptions.none());
  }
  
  public static Skin generateUploadImage(BufferedImage img, SkinOptions options) {
    Preconditions.checkNotNull(img);
    Preconditions.checkNotNull(options);
    for (int i = 0; i < 20; i++) {
      Logger.getLogger("HotCoffee").info(i + "");
      try {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(img, "png", baos);
        InputStream is = new ByteArrayInputStream(baos.toByteArray());
        Connection connection = Jsoup.connect(String.format("https://api.mineskin.org/generate/upload?%s", new Object[] { options.toUrlParam() })).userAgent("MineSkin-JavaClient").method(Connection.Method.POST).data("file", "skin.png", is).ignoreContentType(true).ignoreHttpErrors(true).timeout(40000);
        String body = connection.execute().body();
        JsonObject jsonObject = jsonParser.parse(body).getAsJsonObject();
        if (jsonObject.has("error")) {
          String error = jsonObject.get("error").getAsString();
          Logger.getLogger("HotCoffee").info(error);
        } else {
          return (Skin)gson.fromJson((JsonElement)jsonObject, Skin.class);
        } 
        Thread.sleep(5000L);
      } catch (Exception exception) {
      
      } catch (Throwable throwable) {
        throw new RuntimeException(throwable);
      } 
    } 
    return null;
  }
}
