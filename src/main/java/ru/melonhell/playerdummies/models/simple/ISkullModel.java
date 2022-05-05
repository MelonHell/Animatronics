package ru.melonhell.playerdummies.models.simple;

import ru.melonhell.playerdummies.models.IModel;

public interface ISkullModel extends IModel {
    void setTexture(String texture);
    String getTexture();

    void remove();
}
