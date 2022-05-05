package ru.melonhell.playerdummies.models.player.parts;

public interface IBodyPartWithBend extends IBodyPart {
	double getBendAngle();

	void setBendAngle(double bendAngle);
}
