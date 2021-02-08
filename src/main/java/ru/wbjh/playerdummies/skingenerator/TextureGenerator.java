package ru.wbjh.playerdummies.skingenerator;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;

public class TextureGenerator {

	private static BufferedImage transformArm(BufferedImage sourceSkin, int x, int y, int scale) {

		BufferedImage newArm = new BufferedImage(16*scale, 16*scale, BufferedImage.TYPE_INT_ARGB);
		Graphics g = newArm.getGraphics();
		BufferedImage sub;
		sub = sourceSkin.getSubimage((x+12)*scale, (y+4)*scale, 2*scale, 12*scale);
		g.drawImage(sub, 14*scale, 4*scale, null);
		sub = sourceSkin.getSubimage((x+5)*scale, (y+4)*scale, 8*scale, 12*scale);
		g.drawImage(sub, 6*scale, 4*scale, null);
		sub = sourceSkin.getSubimage((x+8)*scale, y*scale, 2*scale, 4*scale);
		g.drawImage(sub, 10*scale, 0, null);
		sub = sourceSkin.getSubimage((x+5)*scale, y*scale, 4*scale, 4*scale);
		g.drawImage(sub, 6*scale, 0, null);

		return newArm;
	}

	private static BufferedImage mirrorImage(BufferedImage image) {
		AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
		tx.translate(-image.getWidth(null), 0);
		AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
		image = op.filter(image, null);
		return image;
	}

	public static BufferedImage mirrorLimb(BufferedImage sourceSkin, int x, int y, int scale) {
		BufferedImage newLimb = new BufferedImage((16*scale), (16*scale), BufferedImage.TYPE_INT_ARGB);
		Graphics g = newLimb.getGraphics();

		BufferedImage sub;

		sub = sourceSkin.getSubimage((x+4)*scale, (y)*scale, 4*scale, 4*scale);
		g.drawImage(mirrorImage(sub), 4*scale, 0, null);

		sub = sourceSkin.getSubimage((x+8)*scale, (y)*scale, 4*scale, 4*scale);
		g.drawImage(mirrorImage(sub), 8*scale, 0, null);

		sub = sourceSkin.getSubimage((x)*scale, (y+4)*scale, 12*scale, 12*scale);
		g.drawImage(mirrorImage(sub), 0, 4*scale, null);

		sub = sourceSkin.getSubimage((x+12)*scale, (y+4)*scale, 4*scale, 12*scale);
		g.drawImage(mirrorImage(sub), 12*scale, 4*scale, null);

		return newLimb;
	}

	public static void alexToSteve(BufferedImage sourceSkin) {
		int scale = sourceSkin.getWidth()/64;

		Color c = new Color(sourceSkin.getRGB(54*scale, 20*scale), true);
		if (c.getAlpha() == 0) {
			Graphics g = sourceSkin.getGraphics();
			g.drawImage(transformArm(sourceSkin, 40, 16, scale), 40*scale, 16*scale, null);
			g.drawImage(transformArm(sourceSkin, 40, 32, scale), 40*scale, 32*scale, null);
			g.drawImage(transformArm(sourceSkin, 32, 48, scale), 32*scale, 48*scale, null);
			g.drawImage(transformArm(sourceSkin, 48, 48, scale), 48*scale, 48*scale, null);
		}
	}

	public static BufferedImage old32ToNew64(BufferedImage sourceSkin) {
		int scale = sourceSkin.getWidth()/64;

		BufferedImage newSkin = new BufferedImage(64*scale, 64*scale, BufferedImage.TYPE_INT_ARGB);
		Graphics g = newSkin.getGraphics();
		g.drawImage(sourceSkin, 0, 0, null);

		BufferedImage newLeg = mirrorLimb(sourceSkin, 0, 16, scale);
		g.drawImage(newLeg, 16*scale, 48*scale, null);

		BufferedImage newArm = mirrorLimb(sourceSkin, 40, 16, scale);
		g.drawImage(newArm, 32*scale, 48*scale, null);

		return newSkin;
	}

	public static BufferedImage getSubImage(BufferedImage sourceSkin, int x, int y) {
		if (x == 0 && y == 0) return new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);

		int resolution = sourceSkin.getWidth();
		int scale = resolution/64;


		BufferedImage subImage = sourceSkin.getSubimage(x*scale, y*scale, 4*scale, 4*scale);

//		BufferedImage scaledSubImage = new BufferedImage(4*scale, 4*scale, BufferedImage.TYPE_INT_ARGB);
//		scaledSubImage.getGraphics().drawImage(subImage.getScaledInstance(4*scale, 4*scale, Image.SCALE_DEFAULT), 0, 0, null);
		return subImage;

//		if (sourceSkin.getWidth() == 64) {
//			BufferedImage subImage = sourceSkin.getSubimage(x, y, 4, 4);
//
//			final AffineTransform at = AffineTransform.getScaleInstance(2.0, 2.0);
//			final AffineTransformOp ato = new AffineTransformOp(at, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
//
//			BufferedImage scaledSubImage = new BufferedImage(8, 8, BufferedImage.TYPE_INT_ARGB);
//
//			scaledSubImage = ato.filter(subImage, scaledSubImage);
//
//			return scaledSubImage;
//		} else if (sourceSkin.getWidth() == 128) {
//			return sourceSkin.getSubimage(x * 2, y * 2, 8, 8);
//		}
//		return null;
	}

//	public static BufferedImage generateSkinPart(BufferedImage sourceSkin, BodyPartTextureMap bodyPartTextureMap) {
//		return generateSkinPart(sourceSkin, bodyPartTextureMap, false);
//	}
	public static BufferedImage generateSkinPart(BufferedImage sourceSkin, BodyPartTextureMap bodyPartTextureMap) {

		// Различные фиксы
		if (sourceSkin.getWidth() == sourceSkin.getHeight()*2) sourceSkin = old32ToNew64(sourceSkin);
		alexToSteve(sourceSkin);

		int scale = sourceSkin.getWidth()/64;

		if (scale == 1) {
			scale = 2;
			BufferedImage scaled = new BufferedImage(128, 128, BufferedImage.TYPE_INT_ARGB);
			scaled.getGraphics().drawImage(sourceSkin.getScaledInstance(128, 128, Image.SCALE_DEFAULT), 0, 0, null);
			sourceSkin = scaled;
		}

		BufferedImage newSkin;
		newSkin = new BufferedImage(32*scale, 32*scale, BufferedImage.TYPE_INT_ARGB);
		Graphics g = newSkin.getGraphics();

		BufferedImage head_top		= getSubImage(sourceSkin, bodyPartTextureMap.main.top.x, bodyPartTextureMap.main.top.y);
		BufferedImage head_bottom	= getSubImage(sourceSkin, bodyPartTextureMap.main.bottom.x, bodyPartTextureMap.main.bottom.y);
		BufferedImage head_right	= getSubImage(sourceSkin, bodyPartTextureMap.main.right.x, bodyPartTextureMap.main.right.y);
		BufferedImage head_front	= getSubImage(sourceSkin, bodyPartTextureMap.main.front.x, bodyPartTextureMap.main.front.y);
		BufferedImage head_left		= getSubImage(sourceSkin, bodyPartTextureMap.main.left.x, bodyPartTextureMap.main.left.y);
		BufferedImage head_back		= getSubImage(sourceSkin, bodyPartTextureMap.main.back.x, bodyPartTextureMap.main.back.y);

		BufferedImage hat_top		= getSubImage(sourceSkin, bodyPartTextureMap.overlay.top.x, bodyPartTextureMap.overlay.top.y);
		BufferedImage hat_bottom	= getSubImage(sourceSkin, bodyPartTextureMap.overlay.bottom.x, bodyPartTextureMap.overlay.bottom.y);
		BufferedImage hat_right		= getSubImage(sourceSkin, bodyPartTextureMap.overlay.right.x, bodyPartTextureMap.overlay.right.y);
		BufferedImage hat_front		= getSubImage(sourceSkin, bodyPartTextureMap.overlay.front.x, bodyPartTextureMap.overlay.front.y);
		BufferedImage hat_left		= getSubImage(sourceSkin, bodyPartTextureMap.overlay.left.x, bodyPartTextureMap.overlay.left.y);
		BufferedImage hat_back		= getSubImage(sourceSkin, bodyPartTextureMap.overlay.back.x, bodyPartTextureMap.overlay.back.y);

		g.drawImage(head_top, 4*scale, 0, null);
		g.drawImage(head_bottom, 8*scale, 0, null);
		g.drawImage(head_right, 0, 4*scale, null);
		g.drawImage(head_front, 4*scale, 4*scale, null);
		g.drawImage(head_left, 8*scale, 4*scale, null);
		g.drawImage(head_back, 12*scale, 4*scale, null);

		g.drawImage(hat_top, 20*scale, 0, null);
		g.drawImage(hat_bottom, 24*scale, 0, null);
		g.drawImage(hat_right, 16*scale, 4*scale, null);
		g.drawImage(hat_front, 20*scale, 4*scale, null);
		g.drawImage(hat_left, 24*scale, 4*scale, null);
		g.drawImage(hat_back, 28*scale, 4*scale, null);

		//if (fix_skin) newSkin.setRGB(63, 63, (int) (Math.random()*16777215));

		return newSkin;
	}
}
