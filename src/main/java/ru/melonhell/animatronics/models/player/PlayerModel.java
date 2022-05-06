package ru.melonhell.animatronics.models.player;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.animatronics.utils.MathShit;
import ru.melonhell.animatronics.models.player.parts.Body;
import ru.melonhell.animatronics.models.player.parts.Dick;
import ru.melonhell.animatronics.models.player.parts.Head;
import ru.melonhell.animatronics.models.player.parts.Limb;

@Getter
@Setter
public class PlayerModel {

	@Getter
	@Setter
	@AllArgsConstructor
	@NoArgsConstructor
	public static class Pose {
		private Vector charPos = new Vector();
		private Vector headPos = new Vector();
		private Vector bodyPos = new Vector();
		private Vector lLegPos = new Vector();
		private Vector rLegPos = new Vector();
		private Vector lArmPos = new Vector();
		private Vector rArmPos = new Vector();

		private EulerAngle charRot = new EulerAngle(0, 0, 0);
		private EulerAngle headRot = new EulerAngle(0, 0, 0);
		private EulerAngle bodyRot = new EulerAngle(0, 0, 0);
		private EulerAngle lLegRot = new EulerAngle(0, 0, 0);
		private EulerAngle rLegRot = new EulerAngle(0, 0, 0);
		private EulerAngle lArmRot = new EulerAngle(0, 0, 0);
		private EulerAngle rArmRot = new EulerAngle(0, 0, 0);
		private EulerAngle dickRot = new EulerAngle(0, 0, 0);

		private double bodyBend = 0;
		private double lLegBend = 0;
		private double rLegBend = 0;
		private double lArmBend = 0;
		private double rArmBend = 0;
	}

	private boolean hasDick = false;

	private Location location;
	private double yaw;

	private Head head;
	private Body body;
	private Limb lLeg;
	private Limb rLeg;
	private Limb lArm;
	private Limb rArm;
	private Dick dick;

	private Pose pose;

	private final Model model = new Model(location);

	public PlayerModel(Location location) {
		construct(location);
	}

	private void construct(Location location) {
		this.location = location;

		head = new Head(model, location.clone().add(0, 1.5, 0));
		body = new Body(model, location.clone().add(0, 0.75, 0), new Vector(0, -0.375, 0));
		lLeg = new Limb(model, location.clone().add(0.125, 0.75, 0), new Vector(0, 0.375, 0), false);
		rLeg = new Limb(model, location.clone().add(-0.125, 0.75, 0), new Vector(0, 0.375, 0), true);
		lArm = new Limb(model, location.clone().add(0.375, 1.375, 0), new Vector(0, 0.25, 0), false);
		rArm = new Limb(model, location.clone().add(-0.375, 1.375, 0), new Vector(0, 0.25, 0), true);
	}

	public void setHasDick(boolean hasDick) {
		if (this.hasDick == hasDick) return;
		try {
			this.hasDick = hasDick;
			if (hasDick) {
				dick = new Dick(model, location.clone().add(0, 0.75, 0));
			} else {
				dick.remove();
			}
		} catch (Exception ignored) {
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
		model.remove();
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

		body.setLocation(charCenterLoc);
		body.setRotation(bodyCenterRot);
		body.setBendAngle(pose.getBodyBend());
		body.update();

		if (pose.getHeadRot() != null) {
			head.setLocation(pr3d(bodyTopLoc, pose.getHeadPos(), bodyTopRot, 0, 0, 0));
			head.setRotation(MathShit.sum(pose.getHeadRot(), bodyTopRot));
			head.update();
		}
		if (pose.getLArmRot() != null) {
			lArm.setLocation(pr3d(bodyTopLoc, pose.getLArmPos(), bodyTopRot, 0.375, -0.125, 0));
			lArm.setRotation(MathShit.sum(pose.getLArmRot(), bodyTopRot));
			lArm.setBendAngle(-Math.max(pose.getLArmBend(), 0));
			lArm.update();
		}
		if (pose.getRArmRot() != null) {
			rArm.setLocation(pr3d(bodyTopLoc, pose.getRArmPos(), bodyTopRot, -0.375, -0.125, 0));
			rArm.setRotation(MathShit.sum(pose.getRArmRot(), bodyTopRot));
			rArm.setBendAngle(-Math.max(pose.getRArmBend(), 0));
			rArm.update();
		}
		if (pose.getLLegRot() != null) {
			lLeg.setLocation(pr3d(loc, pose.getLLegPos(), rot, 0.125, 0.75, 0));
			lLeg.setRotation(MathShit.sum(pose.getLLegRot(), rot));
			lLeg.setBendAngle(Math.max(pose.getLLegBend(), 0));
			lLeg.update();
		}
		if (pose.getRLegRot() != null) {
			rLeg.setLocation(pr3d(loc, pose.getRLegPos(), rot, -0.125, 0.75, 0));
			rLeg.setRotation(MathShit.sum(pose.getRLegRot(), rot));
			rLeg.setBendAngle(Math.max(pose.getRLegBend(), 0));
			rLeg.update();
		}
		if (dick != null && pose.getDickRot() != null) {
			dick.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rot)), MathShit.sum(pose.getDickRot(), rot));
		}
	}

	public void loadPose(Pose pose, Location location, double yaw) {
		this.location = location;
		this.pose = pose;
		this.yaw = yaw;
		updatePose();
	}
}
