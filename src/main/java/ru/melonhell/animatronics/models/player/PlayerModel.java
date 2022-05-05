package ru.melonhell.animatronics.models.player;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.animatronics.funcs.MathShit;
import ru.melonhell.animatronics.models.player.parts.Body;
import ru.melonhell.animatronics.models.player.parts.Dick;
import ru.melonhell.animatronics.models.player.parts.Head;
import ru.melonhell.animatronics.models.player.parts.Limb;

@Getter
@Setter
public class PlayerModel {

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

	private PlayerModelPose playerModelPose;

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
		if (playerModelPose.getCharPos() != null) {
			double[] result_rotate = MathShit.polarRotate2D(playerModelPose.getCharPos().getX(), playerModelPose.getCharPos().getZ(), yaw);
			loc = new Location(location.getWorld(), result_rotate[0], playerModelPose.getCharPos().getY(), result_rotate[1]).add(location);
		} else loc = location.clone();

		EulerAngle rot = playerModelPose.getCharRot() != null ? playerModelPose.getCharRot().add(0, yaw, 0) : new EulerAngle(0, 0, 0);

		if (playerModelPose.getBodyRot() == null) return;

		Location charCenterLoc = loc.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rot));
		EulerAngle bodyCenterRot = MathShit.sum(playerModelPose.getBodyRot(), rot);
		Location bodyCenterLoc = charCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyCenterRot));
		EulerAngle bodyTopRot = MathShit.sum(new EulerAngle(playerModelPose.getBodyBend(), 0, 0), bodyCenterRot);
		Location bodyTopLoc = bodyCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyTopRot));

		body.setLocation(charCenterLoc);
		body.setRotation(bodyCenterRot);
		body.setBendAngle(playerModelPose.getBodyBend());
		body.update();

		if (playerModelPose.getHeadRot() != null) {
			head.setLocation(pr3d(bodyTopLoc, playerModelPose.getHeadPos(), bodyTopRot, 0, 0, 0));
			head.setRotation(MathShit.sum(playerModelPose.getHeadRot(), bodyTopRot));
			head.update();
		}
		if (playerModelPose.getLArmRot() != null) {
			lArm.setLocation(pr3d(bodyTopLoc, playerModelPose.getLArmPos(), bodyTopRot, 0.375, -0.125, 0));
			lArm.setRotation(MathShit.sum(playerModelPose.getLArmRot(), bodyTopRot));
			lArm.setBendAngle(-Math.max(playerModelPose.getLArmBend(), 0));
			lArm.update();
		}
		if (playerModelPose.getRArmRot() != null) {
			rArm.setLocation(pr3d(bodyTopLoc, playerModelPose.getRArmPos(), bodyTopRot, -0.375, -0.125, 0));
			rArm.setRotation(MathShit.sum(playerModelPose.getRArmRot(), bodyTopRot));
			rArm.setBendAngle(-Math.max(playerModelPose.getRArmBend(), 0));
			rArm.update();
		}
		if (playerModelPose.getLLegRot() != null) {
			lLeg.setLocation(pr3d(loc, playerModelPose.getLLegPos(), rot, 0.125, 0.75, 0));
			lLeg.setRotation(MathShit.sum(playerModelPose.getLLegRot(), rot));
			lLeg.setBendAngle(Math.max(playerModelPose.getLLegBend(), 0));
			lLeg.update();
		}
		if (playerModelPose.getRLegRot() != null) {
			rLeg.setLocation(pr3d(loc, playerModelPose.getRLegPos(), rot, -0.125, 0.75, 0));
			rLeg.setRotation(MathShit.sum(playerModelPose.getRLegRot(), rot));
			rLeg.setBendAngle(Math.max(playerModelPose.getRLegBend(), 0));
			rLeg.update();
		}
		if (dick != null && playerModelPose.getDickRot() != null) {
			dick.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rot)), MathShit.sum(playerModelPose.getDickRot(), rot));
		}
	}

	public void loadPose(PlayerModelPose playerModelPose, Location location, double yaw) {
		this.location = location;
		this.playerModelPose = playerModelPose;
		this.yaw = yaw;
		updatePose();
	}
}
