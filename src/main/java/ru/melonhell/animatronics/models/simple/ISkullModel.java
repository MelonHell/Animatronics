package ru.melonhell.animatronics.models.simple;

import ru.melonhell.animatronics.models.IModel;

public interface ISkullModel extends IModel {
    void setTexture(String texture);

    String getTexture();

    void remove();
}
