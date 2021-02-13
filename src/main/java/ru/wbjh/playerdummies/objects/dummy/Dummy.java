package ru.wbjh.playerdummies.objects.dummy;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.wbjh.playerdummies.animations.Animations;
import ru.wbjh.playerdummies.animations.Pose;
import ru.wbjh.playerdummies.funcs.MathShit;
import ru.wbjh.playerdummies.legacy.LegacyAnimations;
import ru.wbjh.playerdummies.objects.dummy.bodyparts.*;
import ru.wbjh.playerdummies.skingenerator.SkinGenerator;

@Getter
@Setter
public class Dummy {

	boolean hasDick = false;

	Location location;
	EulerAngle rotation;

	Head head;
	Body body;
	Limb lLeg;
	Limb rLeg;
	Limb lArm;
	Limb rArm;
	Dick dick;

	BodyPart tits;

	Pose pose;

	public Dummy(Location location, EulerAngle rotation) {
		construct(location, rotation);
	}
	public Dummy(Location location) {
		construct(location, new EulerAngle(0, 0, 0));
	}

	private void construct(Location location, EulerAngle rotation) {
		this.location = location;
		this.rotation = rotation;

		tits = new BodyPart(location.clone().add(MathShit.polarRotate3D(0, 0, 0, rotation)), new Vector(0, 0,	0), rotation, 2, 1, 1);

		head = new Head(location.clone().add(MathShit.polarRotate3D(0,		1.5,		0, rotation)), rotation);
		body = new Body(location.clone().add(MathShit.polarRotate3D(0, 		0.75,	0, rotation)), new Vector(0, -0.375,	0), rotation);
		lLeg = new Limb(location.clone().add(MathShit.polarRotate3D(0.125,	0.75,	0, rotation)), new Vector(0, 0.375,	0), rotation, false);
		rLeg = new Limb(location.clone().add(MathShit.polarRotate3D(-0.125,	0.75,	0, rotation)), new Vector(0, 0.375,	0), rotation, true);
		lArm = new Limb(location.clone().add(MathShit.polarRotate3D(0.375,	1.375,	0, rotation)), new Vector(0, 0.25,		0), rotation, false);
		rArm = new Limb(location.clone().add(MathShit.polarRotate3D(-0.375,	1.375,	0, rotation)), new Vector(0, 0.25, 	0), rotation, true);
	}

	public void setHasDick(boolean hasDick) {
		if (this.hasDick == hasDick) return;
		this.hasDick = hasDick;
		if (hasDick) {
			dick = new Dick(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), rotation);
		} else {
			dick.remove();
		}
	}

	public void remove() {
		head.remove();
		body.remove();
		lLeg.remove();
		rLeg.remove();
		lArm.remove();
		rArm.remove();
		if (dick != null) dick.remove();
	}

	static Location pr3d(Location location, Vector pos, EulerAngle rotation, double x, double y, double z) {
		if (pos == null) pos = new Vector(0, 0, 0);
		return location.clone().add(MathShit.polarRotate3D(pos.add(new Vector(x, y, z)), rotation));
	}

	public void updatePose() {

		if (pose.getBodyRot() == null) return;

		Location charCenterLoc = location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation));
		EulerAngle bodyCenterRot = MathShit.sum(pose.getBodyRot(), rotation);
		Location bodyCenterLoc = charCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyCenterRot));
		EulerAngle bodyTopRot = MathShit.sum(new EulerAngle(pose.getBodyBend(), 0, 0), bodyCenterRot);
		Location bodyTopLoc = bodyCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyTopRot));

		body.move(charCenterLoc, bodyCenterRot, pose.getBodyBend());

		//tits.move(pr3d(bodyTopLoc,));

		if (pose.getHeadRot() != null) head.move(pr3d(bodyTopLoc, pose.getHeadPos(), bodyTopRot, 0, 0, 0), MathShit.sum(pose.getHeadRot(), bodyTopRot));
		if (pose.getLArmRot() != null) lArm.move(pr3d(bodyTopLoc, pose.getLArmPos(), bodyTopRot, 0.375, -0.125, 0), MathShit.sum(pose.getLArmRot(), bodyTopRot), -pose.getLArmBend());
		if (pose.getRArmRot() != null) rArm.move(pr3d(bodyTopLoc, pose.getRArmPos(), bodyTopRot, -0.375, -0.125, 0), MathShit.sum(pose.getRArmRot(), bodyTopRot), -pose.getRArmBend());
		if (pose.getLLegRot() != null) lLeg.move(pr3d(location, pose.getLLegPos(), rotation, 0.125, 0.75, 0), MathShit.sum(pose.getLLegRot(), rotation), pose.getLLegBend());
		if (pose.getRLegRot() != null) rLeg.move(pr3d(location, pose.getRLegPos(), rotation, -0.125, 0.75, 0), MathShit.sum(pose.getRLegRot(), rotation), pose.getRLegBend());

		if (dick != null && pose.getDickRot() != null) dick.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), MathShit.sum(pose.getDickRot(), rotation));
	}

	public void setSkin(String skin_name) {
		SkinGenerator.loadSkin(skin_name, this);
	}
	public void setSkin(String skin_name, String customHead) {
		SkinGenerator.loadSkin(skin_name, this, customHead);
	}

	public void loadPose(Pose pose, Location location, double yaw) {
		if (pose.getCharPos() != null) {
			double[] result_rotate = MathShit.polarRotate2D(pose.getCharPos().getX(), pose.getCharPos().getZ(), yaw);
			this.location = new Location(this.location.getWorld(), result_rotate[0], pose.getCharPos().getY(), result_rotate[1]).add(location);
		}
		this.pose = pose;
		if (pose.getCharRot() != null) this.rotation = pose.getCharRot().add(0, yaw, 0);
		updatePose();
	}

//	@Deprecated
//	public void runAnimation(FileConfiguration fc, int id, double rotation, int repeats, Runnable callback) {
//		new LegacyAnimations().runAnimation(fc, id, this, rotation, repeats, callback);
//	}
}
