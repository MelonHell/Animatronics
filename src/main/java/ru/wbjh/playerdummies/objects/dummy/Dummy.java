package ru.wbjh.playerdummies.objects.dummy;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.wbjh.playerdummies.animations.Pose;
import ru.wbjh.playerdummies.funcs.MathShit;
import ru.wbjh.playerdummies.objects.dummy.bodyparts.*;

@Getter
@Setter
public class Dummy {

	boolean hasDick = false;

	Location location;
//	EulerAngle rotation;
	double yaw;

	Head head;
	Body body;
	Limb lLeg;
	Limb rLeg;
	Limb lArm;
	Limb rArm;
	Dick dick;

	BodyPart tits;

	Pose pose;

	public Dummy(Location location) {
		construct(location);
	}

	private void construct(Location location) {
		this.location = location;

//		tits = new BodyPart(location.clone(), new Vector(0, 0,	0), 2, 1, 1);

		head = new Head(location.clone().add(0,		1.5,		0));
		body = new Body(location.clone().add(0, 		0.75,	0), new Vector(0, -0.375,	0));
		lLeg = new Limb(location.clone().add(0.125,	0.75,	0), new Vector(0, 0.375,	0), false);
		rLeg = new Limb(location.clone().add(-0.125,	0.75,	0), new Vector(0, 0.375,	0), true);
		lArm = new Limb(location.clone().add(0.375,	1.375,	0), new Vector(0, 0.25,		0), false);
		rArm = new Limb(location.clone().add(-0.375,	1.375,	0), new Vector(0, 0.25, 	0), true);
	}

	public void setHasDick(boolean hasDick) {
		if (this.hasDick == hasDick) return;
		this.hasDick = hasDick;
		if (hasDick) {
			dick = new Dick(location.clone().add(0, 0.75, 0));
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

		Location loc;
		if (pose.getCharPos() != null) {
			double[] result_rotate = MathShit.polarRotate2D(pose.getCharPos().getX(), pose.getCharPos().getZ(), yaw);
			loc = new Location(location.getWorld(), result_rotate[0], pose.getCharPos().getY(), result_rotate[1]).add(location);
		} else loc = location.clone();

		EulerAngle rot = pose.getCharRot() != null ? pose.getCharRot().add(0, yaw, 0) : new EulerAngle(0, 0, 0);

		if (pose.getBodyRot() == null) return;

		Location charCenterLoc = loc.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rot));
		EulerAngle bodyCenterRot = MathShit.sum(pose.getBodyRot(), rot);
		Location bodyCenterLoc = charCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyCenterRot));
		EulerAngle bodyTopRot = MathShit.sum(new EulerAngle(pose.getBodyBend(), 0, 0), bodyCenterRot);
		Location bodyTopLoc = bodyCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyTopRot));

		body.move(charCenterLoc, bodyCenterRot, pose.getBodyBend());

		if (pose.getHeadRot() != null) head.move(pr3d(bodyTopLoc, pose.getHeadPos(), bodyTopRot, 0, 0, 0), MathShit.sum(pose.getHeadRot(), bodyTopRot));
		if (pose.getLArmRot() != null) lArm.move(pr3d(bodyTopLoc, pose.getLArmPos(), bodyTopRot, 0.375, -0.125, 0), MathShit.sum(pose.getLArmRot(), bodyTopRot), pose.getLArmBend() > 0 ? -pose.getLArmBend() : 0);
		if (pose.getRArmRot() != null) rArm.move(pr3d(bodyTopLoc, pose.getRArmPos(), bodyTopRot, -0.375, -0.125, 0), MathShit.sum(pose.getRArmRot(), bodyTopRot), pose.getRArmBend() > 0 ? -pose.getRArmBend() : 0);
		if (pose.getLLegRot() != null) lLeg.move(pr3d(loc, pose.getLLegPos(), rot, 0.125, 0.75, 0), MathShit.sum(pose.getLLegRot(), rot), pose.getLLegBend() > 0 ? pose.getLLegBend() : 0);
		if (pose.getRLegRot() != null) rLeg.move(pr3d(loc, pose.getRLegPos(), rot, -0.125, 0.75, 0), MathShit.sum(pose.getRLegRot(), rot), pose.getRLegBend() > 0 ? pose.getRLegBend() : 0);

		if (dick != null && pose.getDickRot() != null) dick.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rot)), MathShit.sum(pose.getDickRot(), rot));
	}

	public void loadPose(Pose pose, Location location, double yaw) {
//		if (pose.getCharPos() != null) {
////			double[] result_rotate = MathShit.polarRotate2D(pose.getCharPos().getX(), pose.getCharPos().getZ(), yaw);
////			this.location = new Location(this.location.getWorld(), result_rotate[0], pose.getCharPos().getY(), result_rotate[1]).add(location);
//		}
		this.location = location;
		this.pose = pose;
		this.yaw = yaw;
//		if (pose.getCharRot() != null) this.rotation = pose.getCharRot().add(0, yaw, 0);
		updatePose();
	}
}
