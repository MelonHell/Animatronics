package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.wbjh.playerdummies.funcs.MathShit;
import ru.wbjh.playerdummies.objects.dummy.MiniSkull;

public class Body {

    MiniSkull[][] miniSkulls;
    Location location;
    EulerAngle rotation;
    Vector axis;
    @Getter
    Vector attachAxis;
    double bendAngle = 0;

    public Body(Location location, Vector axis) {
        construct(location, axis, new EulerAngle(0, 0, 0));
    }

    public Body(Location location, Vector axis, EulerAngle angle) {
        construct(location, axis, angle);
    }

    private void construct(Location location, Vector axis, EulerAngle rotation) {
        miniSkulls = new MiniSkull[2][4];
        this.location = location;
        this.rotation = rotation;
        this.axis = axis;

        double pos_x;
        double pos_y;
        double pos_z;
        Location skull_loc;

        pos_x = -axis.getX();
        pos_y = (Math.cos(bendAngle) / 4f) + 0.125f - axis.getY();
        pos_z = (Math.sin(bendAngle) / 4f) + 0.125f - axis.getZ();
        attachAxis = new Vector(pos_x, pos_y, pos_z);

        for (int w = 0; w < 2; w++) {
            pos_x = w/4f - 0.125f - axis.getX();
            for (int h = 0; h < 4; h++) {
//                if (h < 2) {
//                    pos_y = (1 - h) * (-Math.cos(bendAngle) / 4f) - axis.getY();
//                    pos_z = (1 - h) * (-Math.sin(bendAngle) / 4f) - axis.getZ() + 0.001;
//                } else {
//                    pos_y = h / 4f - 0.5f - axis.getY();
//                    pos_z = -axis.getZ();
//                }
                if (h == 3) {
                    pos_y = (Math.cos(bendAngle) / 4f) + 1/4f - 3/8f + 0.125f - axis.getY();
                    pos_z = (Math.sin(bendAngle) / 4f) - axis.getZ();
                    //pos_y = (-Math.cos(bendAngle) / 4f) - axis.getY();
                    //pos_z = (-Math.sin(bendAngle) / 4f) - axis.getZ() + 0.001;
                }
                else if (h == 2) {
                    pos_y = 1/4f - 3/8f + 0.125f - axis.getY();
                    //pos_y = -axis.getY();
                    pos_z = -axis.getZ() + 0.001;
                }
                else {
                    pos_y = h/4f - 3/8f + 0.125f - axis.getY();
                    pos_z = -axis.getZ();
                }
                skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation));
                miniSkulls[w][h] = new MiniSkull(skull_loc, rotation.add(h < 2 ? bendAngle : 0, 0, 0));
            }
        }
    }

    public void remove() {
        for (int w = 0; w < 2; w++) {
            for (int h = 0; h < 4; h++) {
                miniSkulls[w][h].remove();
            }
        }
    }

    public void move(Location location, EulerAngle rotation, double bendAngle) {
        this.location = location;
        this.rotation = rotation;
        this.bendAngle = bendAngle;

        activeCheck();

        double pos_x;
        double pos_y;
        double pos_z;
        Location skull_loc;

        for (int w = 0; w < 2; w++) {
            pos_x = w/4f - 0.125f - axis.getX();
            for (int h = 0; h < 4; h++) {
//                if (h < 2) {
//                    pos_y = (1 - h) * (-Math.cos(bendAngle) / 4f) - axis.getY();
//                    pos_z = (1 - h) * (-Math.sin(bendAngle) / 4f) - axis.getZ() + 0.001;
//                } else {
//                    pos_y = h / 4f - 0.5f - axis.getY();
//                    pos_z = -axis.getZ();
//                }
                if (h == 3) {
                    pos_y = (Math.cos(bendAngle) / 4f) + 1/4f - 3/8f + 0.125f - axis.getY();
                    pos_z = (Math.sin(bendAngle) / 4f) - axis.getZ();
                    //pos_y = (-Math.cos(bendAngle) / 4f) - axis.getY();
                    //pos_z = (-Math.sin(bendAngle) / 4f) - axis.getZ() + 0.001;
                }
                else if (h == 2) {
                    pos_y = 1/4f - 3/8f + 0.125f - axis.getY();
                    //pos_y = -axis.getY();
                    pos_z = -axis.getZ() + 0.001;
                }
                else {
                    pos_y = h/4f - 3/8f + 0.125f - axis.getY();
                    pos_z = -axis.getZ();
                }
                skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation));
                miniSkulls[w][h].move(skull_loc, rotation.add(h > 1 ? bendAngle : 0, 0, 0));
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

    private void activeCheck() {
        for (int w = 0; w < 2; w++) {
            miniSkulls[w][2].setActive(bendAngle % Math.PI != 0);
        }
    }
}
