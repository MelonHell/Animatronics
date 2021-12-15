package ru.melonhell.playerdummies.skins.uploaders;

import net.skinsrestorer.api.property.IProperty;
import net.skinsrestorer.bukkit.SkinsRestorer;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

public class MineskinUploader implements ISkinUploader {

    static String url_format = "https://api.mineskin.org/generate/upload?name=&model=%s&visibility=0";

    public IProperty upload(BufferedImage img) {
        for (int i = 0; i < 20; i++) {
            try {
                String skinType = guessSkinType(img);
                String url = String.format(url_format, skinType);

                CloseableHttpClient httpClient = HttpClients.createDefault();
                HttpPost uploadFile = new HttpPost(url);

                ByteArrayOutputStream os = new ByteArrayOutputStream();
                ImageIO.write(img, "png", os);

                MultipartEntityBuilder builder = MultipartEntityBuilder.create();
                builder.addBinaryBody("file", os.toByteArray());

                uploadFile.setEntity(builder.build());
                String response = EntityUtils.toString(httpClient.execute(uploadFile).getEntity());

                JSONObject obj = (JSONObject) new JSONParser().parse(response);
                JSONObject data = (JSONObject) obj.get("data");
                JSONObject texture = (JSONObject) data.get("texture");
                String value = (String) texture.get("value");
                String signature = (String) texture.get("signature");

                return SkinsRestorer.getPlugin(SkinsRestorer.class).getMojangAPI().createProperty("textures", value, signature);

            } catch (Exception ignored) {
            }
            try {
                Thread.sleep(5000);
            } catch (InterruptedException ignored) {
            }
        }
        return null;
    }

    private String guessSkinType(BufferedImage img) {
        try {
            BufferedImage image = img.getSubimage(54, 20, 2, 12);
            if (image == null) {
                return "steve";
            } else {
                for (int y = 0; y < image.getHeight(); ++y) {
                    for (int x = 0; x < image.getWidth(); ++x) {
                        int clr = image.getRGB(x, y);
                        int alpha = (clr & -16777216) >> 24;
                        int red = (clr & 16711680) >> 16;
                        int green = (clr & '\uff00') >> 8;
                        int blue = clr & 255;
                        if (alpha != 0 && (red != 255 && red != 0 || green != 255 && green != 0 || blue != 255 && blue != 0)) {
                            return "steve";
                        }
                    }
                }
                return "slim";
            }
        } catch (Exception var10) {
            return "steve";
        }
    }

}
