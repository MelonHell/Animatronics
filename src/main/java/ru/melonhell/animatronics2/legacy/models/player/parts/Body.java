package ru.melonhell.animatronics2.legacy.models.player.parts;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.Vector3D;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.math.MathShit;
import ru.melonhell.animatronics2.legacy.models.simple.MiniSkullModel;
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory;

@Getter
@Setter
public class Body implements IBodyPartWithBend {

    @Getter(AccessLevel.NONE)
    private final MiniSkullModel[][] miniSkulls;
    private Location location;
    private QuaternionRotation rotation;
    private Vector axis;
    private double bendAngle = 0;

    public Body(ModelStandFactory modelStandFactory, Location location, Vector axis) {
        this(modelStandFactory, location, axis, QuaternionRotation.identity());
    }

    public Body(ModelStandFactory modelStandFactory, Location location, Vector axis, QuaternionRotation rotation) {
        miniSkulls = new MiniSkullModel[2][4];
        this.location = location;
        this.rotation = rotation;
        this.axis = axis;

        double pos_x;
        double pos_y;
        double pos_z;
        Location skull_loc;

        for (int w = 0; w < 2; w++) {
            pos_x = w / 4f - 0.125f - axis.getX();
            for (int h = 0; h < 4; h++) {
                if (h == 3) {
                    pos_y = (Math.cos(bendAngle) / 4f) + 1 / 4f - 3 / 8f + 0.125f - axis.getY();
                    pos_z = (Math.sin(bendAngle) / 4f) - axis.getZ();
                } else if (h == 2) {
                    pos_y = 1 / 4f - 3 / 8f + 0.125f - axis.getY();
                    pos_z = -axis.getZ() + 0.001;
                } else {
                    pos_y = h / 4f - 3 / 8f + 0.125f - axis.getY();
                    pos_z = -axis.getZ();
                }
                skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, this.rotation));
                double angle = h > 1 ? bendAngle : 0;
                miniSkulls[w][h] = new MiniSkullModel(modelStandFactory, skull_loc, QuaternionRotation.fromAxisAngle(Vector3D.of(1, 0, 0), angle).multiply(rotation));
            }
        }
    }

    @Override
    public void remove() {
        for (int w = 0; w < 2; w++) {
            for (int h = 0; h < 4; h++) {
                miniSkulls[w][h].remove();
            }
        }
    }

    @Override
    public void update() {
        double pos_x;
        double pos_y;
        double pos_z;
        Location skull_loc;

        for (int w = 0; w < 2; w++) {
            pos_x = w / 4f - 0.125f - axis.getX();
            for (int h = 0; h < 4; h++) {
                if (h == 3) {
                    pos_y = (Math.cos(bendAngle) / 4f) + 1 / 4f - 3 / 8f + 0.125f - axis.getY();
                    pos_z = (Math.sin(bendAngle) / 4f) - axis.getZ();
                } else if (h == 2) {
                    pos_y = 1 / 4f - 3 / 8f + 0.125f - axis.getY();
                    pos_z = -axis.getZ() + 0.001;
                } else {
                    pos_y = h / 4f - 3 / 8f + 0.125f - axis.getY();
                    pos_z = -axis.getZ();
                }
                skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation));
                double angle = h > 1 ? bendAngle : 0;
                miniSkulls[w][h].teleport(skull_loc, QuaternionRotation.fromAxisAngle(Vector3D.of(1, 0, 0), angle).multiply(rotation));
            }
        }
    }

    public void setMiniSkullTexture(int w, int h, String texture) {
        if (h == 0)
            miniSkulls[w][0].setTexture(texture);
        if (h == 1) {
            miniSkulls[w][1].setTexture(texture);
            miniSkulls[w][2].setTexture(texture);
        }
        if (h == 2)
            miniSkulls[w][3].setTexture(texture);
    }
}
