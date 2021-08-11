package ru.melonhell.playerdummies.skins.uploaders;

import net.skinsrestorer.api.property.IProperty;

import java.awt.image.BufferedImage;

public interface ISkinUploader {
    IProperty upload(BufferedImage img);
}
