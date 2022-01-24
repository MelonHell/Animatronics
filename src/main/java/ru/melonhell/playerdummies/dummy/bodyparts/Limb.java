package ru.melonhell.playerdummies.dummy.bodyparts;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.dummy.MiniSkull;
import ru.melonhell.playerdummies.funcs.MathShit;

public class Limb {

    MiniSkull[] miniSkulls;
    Location location;
    EulerAngle rotation;
    Vector axis;
    boolean isRight;
    double bendAngle = 0;

    public Limb(Model model, Location location, Vector axis, boolean isRight) {
        construct(model, location, axis, new EulerAngle(0, 0, 0), isRight);
    }

    public Limb(Model model, Location location, Vector axis, EulerAngle rotation, boolean isRight) {
        construct(model, location, axis, rotation, isRight);
    }

    private void construct(Model model, Location location, Vector axis, EulerAngle rotation, boolean isRight) {
        miniSkulls = new MiniSkull[4];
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
            miniSkulls[h] = new MiniSkull(model, skull_loc, rotation.add(h < 2 ? bendAngle : 0, 0, 0));
        }
    }

    public void remove() {
        for (int h = 0; h < 4; h++) {
            miniSkulls[h].remove();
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
            miniSkulls[h].move(skull_loc, rotation.add(h < 2 ? bendAngle : 0, 0, 0));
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

    private void activeCheck() {
        miniSkulls[2].setActive(bendAngle % Math.PI != 0);
    }
}
