package ru.melonhell.animatronics2.legacy.models.player;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.Vector3D;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.apache.commons.geometry.euclidean.twod.Vector2D;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.math.MathShit;
import ru.melonhell.animatronics2.legacy.models.Model;
import ru.melonhell.animatronics2.legacy.models.player.parts.Body;
import ru.melonhell.animatronics2.legacy.models.player.parts.Head;
import ru.melonhell.animatronics2.legacy.models.player.parts.Limb;
import ru.melonhell.animatronics2.legacy.models.pose.PlayerModelPose;
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory;

@Getter
@Setter
public class PlayerModel implements Model {
    private ModelStandFactory modelStandFactory;
    private Location location;

    private Head head;
    private Body body;
    private Limb lLeg;
    private Limb rLeg;
    private Limb lArm;
    private Limb rArm;

    private PlayerModelPose pose;

    public PlayerModel(ModelStandFactory modelStandFactory, Location location) {
        this.modelStandFactory = modelStandFactory;
        this.location = location;
        head = new Head(modelStandFactory, location.clone().add(0, 1.5, 0));
        body = new Body(modelStandFactory, location.clone().add(0, 0.75, 0), new Vector(0, -0.375, 0));
        lLeg = new Limb(modelStandFactory, location.clone().add(0.125, 0.75, 0), new Vector(0, 0.375, 0), false);
        rLeg = new Limb(modelStandFactory, location.clone().add(-0.125, 0.75, 0), new Vector(0, 0.375, 0), true);
        lArm = new Limb(modelStandFactory, location.clone().add(0.375, 1.375, 0), new Vector(0, 0.25, 0), false);
        rArm = new Limb(modelStandFactory, location.clone().add(-0.375, 1.375, 0), new Vector(0, 0.25, 0), true);
    }

    @Override
    public void remove() {
        head.remove();
        body.remove();
        lLeg.remove();
        rLeg.remove();
        lArm.remove();
        rArm.remove();
    }

    private Location pr3d(Location location, Vector pos, EulerAngle rotation, double x, double y, double z) {
        if (pos == null) pos = new Vector(0, 0, 0);
        return location.clone().add(MathShit.polarRotate3D(pos.add(new Vector(x, y, z)), rotation));
    }

    public void updatePose() {

        Location loc;
        if (pose.getCharPos() != null) {
            Vector2D result_rotate = MathShit.polarRotate2D(pose.getCharPos().getX(), pose.getCharPos().getZ(), Math.toRadians(location.getYaw()));
            loc = new Location(location.getWorld(), result_rotate.getX(), pose.getCharPos().getY(), result_rotate.getY()).add(location);
        } else loc = location.clone();

        QuaternionRotation rot = pose.getCharRot().multiply(QuaternionRotation.fromAxisAngle(Vector3D.of(0, 1, 0), Math.toRadians(location.getYaw())));
        EulerAngle rotEuler = MathShit.toEulerAngle(rot);

        if (pose.getBodyRot() == null) return;

        Location charCenterLoc = loc.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rot));
        QuaternionRotation bodyCenterRot = pose.getBodyRot().multiply(rot);
        Location bodyCenterLoc = charCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyCenterRot));

        QuaternionRotation bodyTopRot = pose.getCharRot().multiply(QuaternionRotation.fromAxisAngle(Vector3D.of(-1, 0, 0), Math.toRadians(pose.getBodyBend()))).multiply(bodyCenterRot);
        EulerAngle bodyTopRotEuler = MathShit.toEulerAngle(bodyTopRot);
        Location bodyTopLoc = bodyCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyTopRot));

        body.setLocation(charCenterLoc);
        body.setRotation(bodyCenterRot);
        body.setBendAngle(pose.getBodyBend());
        body.update();

        if (pose.getHeadRot() != null) {
            head.setLocation(pr3d(bodyTopLoc, pose.getHeadPos(), bodyTopRotEuler, 0, 0, 0));
            head.setRotation(pose.getHeadRot().multiply(bodyTopRot));
            head.update();
        }
        if (pose.getLArmRot() != null) {
            lArm.setLocation(pr3d(bodyTopLoc, pose.getLArmPos(), bodyTopRotEuler, 0.375, -0.125, 0));
            lArm.setRotation(pose.getLArmRot().multiply(bodyTopRot));
            lArm.setBendAngle(-Math.max(pose.getLArmBend(), 0));
            lArm.update();
        }
        if (pose.getRArmRot() != null) {
            rArm.setLocation(pr3d(bodyTopLoc, pose.getRArmPos(), bodyTopRotEuler, -0.375, -0.125, 0));
            rArm.setRotation(pose.getRArmRot().multiply(bodyTopRot));
            rArm.setBendAngle(-Math.max(pose.getRArmBend(), 0));
            rArm.update();
        }
        if (pose.getLLegRot() != null) {
            lLeg.setLocation(pr3d(loc, pose.getLLegPos(), rotEuler, 0.125, 0.75, 0));
            lLeg.setRotation(pose.getLLegRot().multiply(rot));
            lLeg.setBendAngle(Math.max(pose.getLLegBend(), 0));
            lLeg.update();
        }
        if (pose.getRLegRot() != null) {
            rLeg.setLocation(pr3d(loc, pose.getRLegPos(), rotEuler, -0.125, 0.75, 0));
            rLeg.setRotation(pose.getRLegRot().multiply(rot));
            rLeg.setBendAngle(Math.max(pose.getRLegBend(), 0));
            rLeg.update();
        }
    }

    public void loadPose(PlayerModelPose pose, Location location) {
        this.location = location;
        this.pose = pose;
        updatePose();
    }
}
