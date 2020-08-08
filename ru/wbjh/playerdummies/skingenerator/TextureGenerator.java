package ru.wbjh.playerdummies.skingenerator;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import ru.wbjh.playerdummies.objects.SkinPartInfo;

public class TextureGenerator {
  private static BufferedImage transformArm(BufferedImage sourceSkin, int x, int y, int multiply) {
    BufferedImage newArm = new BufferedImage(16 * multiply, 16 * multiply, 2);
    Graphics g = newArm.getGraphics();
    BufferedImage sub = sourceSkin.getSubimage((x + 12) * multiply, (y + 4) * multiply, 2 * multiply, 12 * multiply);
    g.drawImage(sub, 14 * multiply, 4 * multiply, null);
    sub = sourceSkin.getSubimage((x + 5) * multiply, (y + 4) * multiply, 8 * multiply, 12 * multiply);
    g.drawImage(sub, 6 * multiply, 4 * multiply, null);
    sub = sourceSkin.getSubimage((x + 8) * multiply, y * multiply, 2 * multiply, 4 * multiply);
    g.drawImage(sub, 10 * multiply, 0, null);
    sub = sourceSkin.getSubimage((x + 5) * multiply, y * multiply, 4 * multiply, 4 * multiply);
    g.drawImage(sub, 6 * multiply, 0, null);
    return newArm;
  }
  
  private static BufferedImage mirrorImage(BufferedImage image) {
    AffineTransform tx = AffineTransform.getScaleInstance(-1.0D, 1.0D);
    tx.translate(-image.getWidth(null), 0.0D);
    AffineTransformOp op = new AffineTransformOp(tx, 1);
    image = op.filter(image, (BufferedImage)null);
    return image;
  }
  
  public static BufferedImage mirrorLimb(BufferedImage sourceSkin, int x, int y, int multiply) {
    BufferedImage newLimb = new BufferedImage(16 * multiply, 16 * multiply, 2);
    Graphics g = newLimb.getGraphics();
    BufferedImage sub = sourceSkin.getSubimage((x + 4) * multiply, (y + 0) * multiply, 4 * multiply, 4 * multiply);
    g.drawImage(mirrorImage(sub), 4 * multiply, 0, null);
    sub = sourceSkin.getSubimage((x + 8) * multiply, (y + 0) * multiply, 4 * multiply, 4 * multiply);
    g.drawImage(mirrorImage(sub), 8 * multiply, 0, null);
    sub = sourceSkin.getSubimage((x + 0) * multiply, (y + 4) * multiply, 12 * multiply, 12 * multiply);
    g.drawImage(mirrorImage(sub), 0, 4 * multiply, null);
    sub = sourceSkin.getSubimage((x + 12) * multiply, (y + 4) * multiply, 4 * multiply, 12 * multiply);
    g.drawImage(mirrorImage(sub), 12 * multiply, 4 * multiply, null);
    return newLimb;
  }
  
  public static BufferedImage alexToSteve(BufferedImage sourceSkin) {
    int multiply = sourceSkin.getWidth() / 64;
    Color c = new Color(sourceSkin.getRGB(54 * multiply, 20 * multiply), true);
    if (c.getAlpha() == 0) {
      Graphics g = sourceSkin.getGraphics();
      g.drawImage(transformArm(sourceSkin, 40, 16, multiply), 40 * multiply, 16 * multiply, null);
      g.drawImage(transformArm(sourceSkin, 40, 32, multiply), 40 * multiply, 32 * multiply, null);
      g.drawImage(transformArm(sourceSkin, 32, 48, multiply), 32 * multiply, 48 * multiply, null);
      g.drawImage(transformArm(sourceSkin, 48, 48, multiply), 48 * multiply, 48 * multiply, null);
    } 
    return sourceSkin;
  }
  
  public static BufferedImage old32ToNew64(BufferedImage sourceSkin) {
    int multiply = sourceSkin.getWidth() / 64;
    BufferedImage newSkin = new BufferedImage(64 * multiply, 64 * multiply, 2);
    Graphics g = newSkin.getGraphics();
    g.drawImage(sourceSkin, 0, 0, null);
    BufferedImage newLeg = mirrorLimb(sourceSkin, 0, 16, multiply);
    g.drawImage(newLeg, 16, 48, null);
    BufferedImage newArm = mirrorLimb(sourceSkin, 40, 16, multiply);
    g.drawImage(newArm, 32, 48, null);
    return newSkin;
  }
  
  public static BufferedImage getSubImage(BufferedImage sourceSkin, int x, int y) {
    if (x == 0 && y == 0)
      return new BufferedImage(8, 8, 2); 
    if (sourceSkin.getWidth() == 64) {
      BufferedImage subImage = sourceSkin.getSubimage(x, y, 4, 4);
      AffineTransform at = AffineTransform.getScaleInstance(2.0D, 2.0D);
      AffineTransformOp ato = new AffineTransformOp(at, 1);
      BufferedImage scaledSubImage = new BufferedImage(8, 8, 2);
      scaledSubImage = ato.filter(subImage, scaledSubImage);
      return scaledSubImage;
    } 
    if (sourceSkin.getWidth() == 128)
      return sourceSkin.getSubimage(x * 2, y * 2, 8, 8); 
    return null;
  }
  
  public static BufferedImage generateSkinPart(BufferedImage sourceSkin, SkinPartInfo spi_head, SkinPartInfo spi_hat, boolean fix_skin) {
    BufferedImage newSkin = new BufferedImage(64, 64, 2);
    Graphics g = newSkin.getGraphics();
    if (sourceSkin.getWidth() != sourceSkin.getHeight()) {
      sourceSkin = old32ToNew64(sourceSkin);
    } else {
      sourceSkin = alexToSteve(sourceSkin);
    } 
    BufferedImage head_top = getSubImage(sourceSkin, spi_head.x_top, spi_head.y_top);
    BufferedImage head_bottom = getSubImage(sourceSkin, spi_head.x_bottom, spi_head.y_bottom);
    BufferedImage head_right = getSubImage(sourceSkin, spi_head.x_right, spi_head.y_right);
    BufferedImage head_front = getSubImage(sourceSkin, spi_head.x_front, spi_head.y_front);
    BufferedImage head_left = getSubImage(sourceSkin, spi_head.x_left, spi_head.y_left);
    BufferedImage head_back = getSubImage(sourceSkin, spi_head.x_back, spi_head.y_back);
    BufferedImage hat_top = getSubImage(sourceSkin, spi_hat.x_top, spi_hat.y_top);
    BufferedImage hat_bottom = getSubImage(sourceSkin, spi_hat.x_bottom, spi_hat.y_bottom);
    BufferedImage hat_right = getSubImage(sourceSkin, spi_hat.x_right, spi_hat.y_right);
    BufferedImage hat_front = getSubImage(sourceSkin, spi_hat.x_front, spi_hat.y_front);
    BufferedImage hat_left = getSubImage(sourceSkin, spi_hat.x_left, spi_hat.y_left);
    BufferedImage hat_back = getSubImage(sourceSkin, spi_hat.x_back, spi_hat.y_back);
    g.drawImage(head_top, 8, 0, null);
    g.drawImage(head_bottom, 16, 0, null);
    g.drawImage(head_right, 0, 8, null);
    g.drawImage(head_front, 8, 8, null);
    g.drawImage(head_left, 16, 8, null);
    g.drawImage(head_back, 24, 8, null);
    g.drawImage(hat_top, 40, 0, null);
    g.drawImage(hat_bottom, 48, 0, null);
    g.drawImage(hat_right, 32, 8, null);
    g.drawImage(hat_front, 40, 8, null);
    g.drawImage(hat_left, 48, 8, null);
    g.drawImage(hat_back, 56, 8, null);
    if (fix_skin)
      newSkin.setRGB(63, 63, (int)(Math.random() * 1.6777215E7D)); 
    return newSkin;
  }
}
