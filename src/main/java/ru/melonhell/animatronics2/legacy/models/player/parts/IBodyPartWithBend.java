package ru.melonhell.animatronics2.legacy.models.player.parts;

public interface IBodyPartWithBend extends IBodyPart {
    double getBendAngle();

    void setBendAngle(double bendAngle);
}
