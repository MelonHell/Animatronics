package ru.melonhell.animatronics.models.player.parts;

public interface IBodyPartWithBend extends IBodyPart {
    double getBendAngle();

    void setBendAngle(double bendAngle);
}
