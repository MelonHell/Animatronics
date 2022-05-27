package ru.melonhell.animatronics.models.player;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.models.Model;
import ru.melonhell.animatronics.models.player.parts.Body;
import ru.melonhell.animatronics.models.player.parts.Head;
import ru.melonhell.animatronics.models.player.parts.Limb;
import ru.melonhell.animatronics.models.pose.PlayerModelPose;
import ru.melonhell.animatronics.utils.MathShit;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;

@Getter
@Setter
public class PlayerModel implements Model {

    private boolean hasDick = false;

    private PacketStandGroup standGroup;
    private Location location;

    private Head head;
    private Body body;
    private Limb lLeg;
    private Limb rLeg;
    private Limb lArm;
    private Limb rArm;

    private PlayerModelPose pose;

    public PlayerModel(PacketStandGroup standGroup, Location location) {
        this.standGroup = standGroup;
        this.location = location;
        head = new Head(standGroup, location.clone().add(0, 1.5, 0));
        body = new Body(standGroup, location.clone().add(0, 0.75, 0), new Vector(0, -0.375, 0));
        lLeg = new Limb(standGroup, location.clone().add(0.125, 0.75, 0), new Vector(0, 0.375, 0), false);
        rLeg = new Limb(standGroup, location.clone().add(-0.125, 0.75, 0), new Vector(0, 0.375, 0), true);
        lArm = new Limb(standGroup, location.clone().add(0.375, 1.375, 0), new Vector(0, 0.25, 0), false);
        rArm = new Limb(standGroup, location.clone().add(-0.375, 1.375, 0), new Vector(0, 0.25, 0), true);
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

    static Location pr3d(Location location, Vector pos, EulerAngle rotation, double x, double y, double z) {
        if (pos == null) pos = new Vector(0, 0, 0);
        return location.clone().add(MathShit.polarRotate3D(pos.add(new Vector(x, y, z)), rotation));
    }

    public void updatePose() {

        Location loc;
        if (pose.getCharPos() != null) {
            Vector2D result_rotate = MathShit.polarRotate2D(pose.getCharPos().getX(), pose.getCharPos().getZ(), Math.toRadians(location.getYaw()));
            loc = new Location(location.getWorld(), result_rotate.getX(), pose.getCharPos().getY(), result_rotate.getY()).add(location);
        } else loc = location.clone();

        EulerAngle rot = MathShit.convertRotationToXZY(pose.getCharRot()).add(0, Math.toRadians(location.getYaw()), 0);

        if (pose.getBodyRot() == null) return;

        Location charCenterLoc = loc.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rot));
        EulerAngle bodyCenterRot = MathShit.sum(MathShit.convertRotationToXZY(pose.getBodyRot()), rot);
        Location bodyCenterLoc = charCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyCenterRot));
        EulerAngle bodyTopRot = MathShit.sum(new EulerAngle(pose.getBodyBend(), 0, 0), bodyCenterRot);
        Location bodyTopLoc = bodyCenterLoc.clone().add(MathShit.polarRotate3D(0, 0.375, 0, bodyTopRot));

        body.setLocation(charCenterLoc);
        body.setRotation(bodyCenterRot);
        body.setBendAngle(pose.getBodyBend());
        body.update();

        if (pose.getHeadRot() != null) {
            head.setLocation(pr3d(bodyTopLoc, pose.getHeadPos(), bodyTopRot, 0, 0, 0));
            head.setRotation(MathShit.sum(MathShit.convertRotationToXZY(pose.getHeadRot()), bodyTopRot));
            head.update();
        }
        if (pose.getLArmRot() != null) {
            lArm.setLocation(pr3d(bodyTopLoc, pose.getLArmPos(), bodyTopRot, 0.375, -0.125, 0));
            lArm.setRotation(MathShit.sum(MathShit.convertRotationToXZY(pose.getLArmRot()), bodyTopRot));
            lArm.setBendAngle(-Math.max(pose.getLArmBend(), 0));
            lArm.update();
        }
        if (pose.getRArmRot() != null) {
            rArm.setLocation(pr3d(bodyTopLoc, pose.getRArmPos(), bodyTopRot, -0.375, -0.125, 0));
            rArm.setRotation(MathShit.sum(MathShit.convertRotationToXZY(pose.getRArmRot()), bodyTopRot));
            rArm.setBendAngle(-Math.max(pose.getRArmBend(), 0));
            rArm.update();
        }
        if (pose.getLLegRot() != null) {
            lLeg.setLocation(pr3d(loc, pose.getLLegPos(), rot, 0.125, 0.75, 0));
            lLeg.setRotation(MathShit.sum(MathShit.convertRotationToXZY(pose.getLLegRot()), rot));
            lLeg.setBendAngle(Math.max(pose.getLLegBend(), 0));
            lLeg.update();
        }
        if (pose.getRLegRot() != null) {
            rLeg.setLocation(pr3d(loc, pose.getRLegPos(), rot, -0.125, 0.75, 0));
            rLeg.setRotation(MathShit.sum(MathShit.convertRotationToXZY(pose.getRLegRot()), rot));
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
