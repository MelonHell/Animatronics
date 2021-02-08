package ru.wbjh.playerdummies.animations;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;

@Deprecated
public class Pose {
	public EulerAngle dummy;
	public EulerAngle head;
	public EulerAngle body;
	public EulerAngle leftLeg;
	public EulerAngle rightLeg;
	public EulerAngle leftArm;
	public EulerAngle rightArm;
	public EulerAngle dick;
	public double pos_x;
	public double pos_y;
	public double pos_z;

	public Pose(FileConfiguration fileConfiguration, int id) {

		pos_x = fileConfiguration.getDouble("poses." + id + "." + "position" + ".x") / 16f;
		pos_y = fileConfiguration.getDouble("poses." + id + "." + "position" + ".y") / 16f;
		pos_z = fileConfiguration.getDouble("poses." + id + "." + "position" + ".z") / 16f;

		String[] limbs = {"head", "body", "leftLeg", "rightLeg", "leftArm", "rightArm", "dummy", "dick"};
		for (String limbName : limbs) {
			double x = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".x"));
			double y = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".y"));
			double z = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".z"));
			EulerAngle angle;
			angle = new EulerAngle(x, -y, z);
			switch (limbName) {
				case "dummy":
					dummy = angle;
					break;
				case "head":
					head = angle;
					break;
				case "body":
					body = angle;
					break;
				case "leftLeg":
					leftLeg = angle;
					break;
				case "rightLeg":
					rightLeg = angle;
					break;
				case "leftArm":
					leftArm = angle;
					break;
				case "rightArm":
					rightArm = angle;
					break;
				case "dick":
					dick = angle;
					break;
			}
		}
	}

	public Pose(Pose pose1, Pose pose2, Double value) {
		dummy = getAngle(pose1.dummy, pose2.dummy, value);
		head = getAngle(pose1.head, pose2.head, value);
		body = getAngle(pose1.body, pose2.body, value);
		leftLeg = getAngle(pose1.leftLeg, pose2.leftLeg, value);
		rightLeg = getAngle(pose1.rightLeg, pose2.rightLeg, value);
		leftArm = getAngle(pose1.leftArm, pose2.leftArm, value);
		rightArm = getAngle(pose1.rightArm, pose2.rightArm, value);
		dick = getAngle(pose1.dick, pose2.dick, value);

		pos_x = pose1.pos_x + (pose2.pos_x - pose1.pos_x) * value;
		pos_y = pose1.pos_y + (pose2.pos_y - pose1.pos_y) * value;
		pos_z = pose1.pos_z + (pose2.pos_z - pose1.pos_z) * value;
	}

	private EulerAngle getAngle(EulerAngle angle1, EulerAngle angle2, Double value) {
		Double x = angle1.getX() + (angle2.getX() - angle1.getX()) * value;
		Double y = angle1.getY() + (angle2.getY() - angle1.getY()) * value;
		Double z = angle1.getZ() + (angle2.getZ() - angle1.getZ()) * value;

		return new EulerAngle(x, y, z);
	}
}