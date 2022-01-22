package ru.melonhell.playerdummies.skins.uploaders;

import com.mojang.authlib.properties.Property;

import java.awt.image.BufferedImage;

public interface ISkinUploader {
    Property upload(BufferedImage img);
}
