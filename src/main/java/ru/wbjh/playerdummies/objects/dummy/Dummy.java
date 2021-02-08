package ru.wbjh.playerdummies.objects.dummy;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.wbjh.playerdummies.animations.Animations;
import ru.wbjh.playerdummies.animations.Pose;
import ru.wbjh.playerdummies.animationsv2.PoseV2;
import ru.wbjh.playerdummies.funcs.MathShit;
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

	PoseV2 pose;

//	EulerAngle headPose;
//	EulerAngle bodyPose;
//	EulerAngle leftLegPose;
//	EulerAngle rightLegPose;
//	EulerAngle leftArmPose;
//	EulerAngle rightArmPose;
//	EulerAngle dickPose;
//
//	double bodyBend;
//	double leftLegBend;
//	double rightLegBend;
//	double leftArmBend;
//	double rightArmBend;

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

//	static Location pr3d(Location location, Vector pos, EulerAngle rotation, double x, double y, double z, double bend) {
//		if (pos == null) pos = new Vector(0, 0, 0);
//
//		double y1 = 0.375*Math.cos(rotation.getX());
//		double z1 = 0.375*Math.sin(rotation.getX());
//
//		double y2 = 0.375*Math.cos(bend+rotation.getX());
//		double z2 = 0.375*Math.sin(bend+rotation.getX());
//
//		double y3 = 0.75*Math.cos(rotation.getX());
//		double z3 = 0.75*Math.sin(rotation.getX());
//
//		double yf = y1 + y2 ;
//		double zf = z1 + z2 ;
//
//		return location.clone().add(MathShit.polarRotate3D(pos.multiply(0.125).add(new Vector(x, y3/2, z3/2)), rotation));
//	}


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

	public void updatePose_old() {

//		pose.setBodyBend(45);
//		pose.setLArmBend(45);

		if (pose.getBodyRot() == null) return;

		EulerAngle bodyRot = MathShit.sum(pose.getBodyRot(), rotation);
		Location bodyLoc = pr3d(location, pose.getBodyPos(), rotation, 0, 0.75d, 0);
		body.move(bodyLoc, bodyRot, pose.getBodyBend());

		double pos_x = 0;
		double pos_y = (Math.cos(pose.getBodyBend()) * 0.375) + 0.375;
		double pos_z = (Math.sin(pose.getBodyBend()) * 0.375) - 0;
		Location bodyAxisLoc = pr3d(location, pose.getBodyPos(), rotation, pos_x, pos_y, pos_z);
		//Location bodyAxisLoc = pr3d(location, pose.getBodyPos(), rotation, 0, 0.75d, 0);
		EulerAngle bodyAxisRot = MathShit.sum(pose.getBodyRot(), rotation);
		//EulerAngle bodyAxisRot =  MathShit.sum(pose.getBodyRot().add(pose.getBodyBend(), 0, 0), rotation);

//		EulerAngle bodyRot = MathShit.sum(new EulerAngle(pose.getBodyBend(), 0, 0), bodyRot1);
//		Location bodyLoc = pr3d(bodyLoc1, pose.getBodyPos(), bodyRot1, 0, 0.375d, 0);
		//Location bodyLoc = location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation));

		//body.move(pr3d(bodyLoc, pose.getBodyPos(), bodyRot, 0, 0.75d, 0), bodyRot, -pose.getBodyBend());

		if (pose.getHeadRot() != null) head.move(pr3d(bodyAxisLoc, pose.getHeadPos(), bodyAxisRot, 0, 0, 0), MathShit.sum(pose.getHeadRot(), bodyAxisRot));
		if (pose.getLArmRot() != null) lArm.move(pr3d(bodyAxisLoc, pose.getLArmPos(), bodyAxisRot, 0.375d, -0.125d, 0), MathShit.sum(pose.getLArmRot(), bodyAxisRot), -pose.getLArmBend());
		if (pose.getRArmRot() != null) rArm.move(pr3d(bodyAxisLoc, pose.getRArmPos(), bodyAxisRot, -0.375d, -0.125d, 0), MathShit.sum(pose.getRArmRot(), bodyAxisRot), -pose.getRArmBend());
		if (pose.getLLegRot() != null) lLeg.move(pr3d(location, pose.getLLegPos(), rotation, 0.125d, 0.75d, 0), MathShit.sum(pose.getLLegRot(), rotation), pose.getLLegBend());
		if (pose.getRLegRot() != null) rLeg.move(pr3d(location, pose.getRLegPos(), rotation, -0.125d, 0.75d, 0), MathShit.sum(pose.getRLegRot(), rotation), pose.getRLegBend());

		if (dick != null && pose.getDickRot() != null) dick.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), MathShit.sum(pose.getDickRot(), rotation));

//		if (pose.getHeadRot() != null) head.move(bodyLoc.clone().add(MathShit.polarRotate3D(pose.getHeadPos().multiply(0.125).add(new Vector(0, 2.75, 0)), bodyRot)), MathShit.sum(pose.getHeadRot(), bodyRot));
//		if (pose.getLArmRot() != null) leftArm.move(bodyLoc.clone().add(MathShit.polarRotate3D(0.375, 0.625, 0, bodyRot)), MathShit.sum(pose.getLArmRot(), bodyRot), -pose.getLArmBend());
//		if (pose.getRArmRot() != null) rightArm.move(bodyLoc.clone().add(MathShit.polarRotate3D(-0.375, 0.625, 0, bodyRot)), MathShit.sum(pose.getRArmRot(), bodyRot), -pose.getRArmBend());
//
//		if (pose.getLLegRot() != null) leftLeg.move(location.clone().add(MathShit.polarRotate3D(0.125, 0.75, 0, rotation)), MathShit.sum(pose.getLLegRot(), rotation), pose.getLLegBend());
//		if (pose.getRLegRot() != null) rightLeg.move(location.clone().add(MathShit.polarRotate3D(-0.125, 0.75, 0, rotation)), MathShit.sum(pose.getRLegRot(), rotation), pose.getRLegBend());
//		if (dick != null && pose.getDickRot() != null) dick.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), MathShit.sum(pose.getDickRot(), rotation));
	}

	public void setSkin(String skin_name) {
		SkinGenerator.loadSkin(skin_name, this);
	}
	public void setSkin(String skin_name, String customHead) {
		SkinGenerator.loadSkin(skin_name, this, customHead);
	}

	@Deprecated
	public void runAnimation(FileConfiguration fc, int id, double rotation, int repeats, Runnable callback) {
		new Animations().runAnimation(fc, id, this, rotation, repeats, callback);
	}

	@Deprecated
	public void loadPose(Pose pose, Location location, double yaw) {
		EulerAngle dummyRotation = pose.dummy.add(0, yaw, 0);
		double[] result_rotate = MathShit.polarRotate2D(pose.pos_x, pose.pos_z, yaw);
		this.location = new Location(this.location.getWorld(), result_rotate[0], pose.pos_y, result_rotate[1]).add(location);
		rotation = dummyRotation;
//		headPose = pose.head;
//		bodyPose = pose.body;
//		leftLegPose = pose.leftLeg;
//		rightLegPose = pose.rightLeg;
//		leftArmPose = pose.leftArm;
//		rightArmPose = pose.rightArm;
//		dickPose = pose.dick;
		updatePose();
	}

	public void loadPoseV2(PoseV2 pose, Location location, double yaw) {
		if (pose.getCharPos() != null) {
			double[] result_rotate = MathShit.polarRotate2D(pose.getCharPos().getX(), pose.getCharPos().getZ(), yaw);
			this.location = new Location(this.location.getWorld(), result_rotate[0], pose.getCharPos().getY(), result_rotate[1]).add(location);
		}
		this.pose = pose;
		if (pose.getCharRot() != null) this.rotation = pose.getCharRot().add(0, yaw, 0);
//		if (pose.getCharRot() != null) rotation = pose.getCharRot().add(0, yaw, 0);
//		if (pose.getHeadRot() != null) headPose = pose.getHeadRot();
//		if (pose.getBodyRot() != null) bodyPose = pose.getBodyRot();
//		if (pose.getLLegRot() != null) leftLegPose = pose.getLLegRot();
//		if (pose.getRLegRot() != null) rightLegPose = pose.getRLegRot();
//		if (pose.getLArmRot() != null) leftArmPose = pose.getLArmRot();
//		if (pose.getRArmRot() != null) rightArmPose = pose.getRArmRot();
//		if (pose.getDickRot() != null) dickPose = pose.getDickRot();
		updatePose();
	}
}
