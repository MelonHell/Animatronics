package ru.melonhell.animatronics.models.player.parts;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.apache.commons.math3.geometry.euclidean.threed.RotationConvention;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.models.simple.MiniSkullModel;
import ru.melonhell.animatronics.utils.MathShit;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;

@Getter
@Setter
public class Limb implements IBodyPartWithBend {
    @Getter(AccessLevel.NONE)
    private final MiniSkullModel[] miniSkulls;
    private Location location;
    private Rotation rotation;
    private Vector axis;
    private boolean isRight;
    private double bendAngle = 0;

    public Limb(PacketStandGroup standGroup, Location location, Vector axis, boolean isRight) {
        this(standGroup, location, axis, Rotation.IDENTITY, isRight);
    }

    public Limb(PacketStandGroup standGroup, Location location, Vector axis, Rotation rotation, boolean isRight) {
        miniSkulls = new MiniSkullModel[4];
        this.location = location;
        this.rotation = rotation;
        this.axis = axis;
        this.isRight = isRight;

        double pos_x;
        double pos_y;
        double pos_z;
        Location skull_loc;

        for (int h = 0; h < 4; h++) {
            if (h < 2) {
                pos_x = -axis.getX() + (isRight ? 0.001 : -0.001);
                pos_y = (1 - h) * (-Math.cos(bendAngle) / 4f) - axis.getY();
                pos_z = (1 - h) * (-Math.sin(bendAngle) / 4f) - axis.getZ() + 0.001;
            } else {
                pos_x = -axis.getX();
                pos_y = h / 4f - 0.5f - axis.getY();
                pos_z = -axis.getZ();
            }
            skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation));
            double angle = h < 2 ? bendAngle : 0;
            miniSkulls[h] = new MiniSkullModel(standGroup, skull_loc, new Rotation(Vector3D.PLUS_I, angle, RotationConvention.VECTOR_OPERATOR).applyTo(rotation));
        }
    }

    @Override
    public void remove() {
        for (int h = 0; h < 4; h++) {
            miniSkulls[h].remove();
        }
    }

    @Override
    public void update() {
        double pos_x;
        double pos_y;
        double pos_z;
        Location skull_loc;

        for (int h = 0; h < 4; h++) {
            if (h < 2) {
                pos_x = -axis.getX() + (isRight ? 0.001 : -0.001);
                pos_y = (1 - h) * (-Math.cos(bendAngle) / 4f) - axis.getY();
                pos_z = (1 - h) * (-Math.sin(bendAngle) / 4f) - axis.getZ() + 0.001;
            } else {
                pos_x = -axis.getX();
                pos_y = h / 4f - 0.5f - axis.getY();
                pos_z = -axis.getZ();
            }
            skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation));
            double angle = h < 2 ? bendAngle : 0;
            miniSkulls[h].teleport(skull_loc,  new Rotation(Vector3D.PLUS_I, angle, RotationConvention.VECTOR_OPERATOR).applyTo(rotation));
        }

    }

    public void setMiniSkullTexture(int h, String texture) {
        if (h == 0)
            miniSkulls[0].setTexture(texture);
        if (h == 1) {
            miniSkulls[1].setTexture(texture);
            miniSkulls[2].setTexture(texture);
        }
        if (h == 2)
            miniSkulls[3].setTexture(texture);
    }
}
