package ru.melonhell.playerdummies.models.player.parts;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.funcs.MathShit;
import ru.melonhell.playerdummies.models.simple.MiniSkullModel;

@Deprecated
public class LegacyBodyPart {

    public MiniSkullModel[][][] miniSkulls;
    Location location;
    EulerAngle rotation;
    Vector axis;

    int width;
    int height;
    int depth;

    public LegacyBodyPart(Model model, Location location, Vector axis, int width, int height, int depth) {
        construct(model, location, axis, new EulerAngle(0, 0, 0), width, height, depth);
    }

    public LegacyBodyPart(Model model, Location location, Vector axis, EulerAngle angle, int width, int height, int depth) {
        construct(model, location, axis, angle, width, height, depth);
    }

    void construct(Model model, Location location, Vector axis, EulerAngle rotation, int width, int height, int depth) {
        this.location = location;
        this.axis = axis;
        this.rotation = rotation;
        this.width = width;
        this.height = height;
        this.depth = depth;
        miniSkulls = new MiniSkullModel[width][height][depth];

        for (int w = 0; w < width; w++) {
            for (int h = 0; h < height; h++) {
                for (int d = 0; d < depth; d++) {
                    double pos_x = w / 4f - width / 8f + 0.125f - axis.getX();
                    double pos_y = h / 4f - height / 8f + 0.125f - axis.getY();
                    double pos_z = d / 4f - depth / 8f + 0.125f - axis.getZ();
                    Location skull_loc = location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, rotation));
                    miniSkulls[w][h][d] = new MiniSkullModel(model, skull_loc, rotation);
                }
            }
        }
    }

    public void remove() {
        for (int w = 0; w < width; w++) {
            for (int h = 0; h < height; h++) {
                for (int d = 0; d < depth; d++) {
                    miniSkulls[w][h][d].remove();
                }
            }
        }
    }

    public void move(Location loc, EulerAngle angle) {
        for (int w = 0; w < width; w++) {
            for (int h = 0; h < height; h++) {
                for (int d = 0; d < depth; d++) {
                    double pos_x = w / 4f - width / 8f + 0.125f - axis.getX();
                    double pos_y = h / 4f - height / 8f + 0.125f - axis.getY();
                    double pos_z = d / 4f - depth / 8f + 0.125f - axis.getZ();
                    Location skull_loc = loc.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, angle));
                    miniSkulls[w][h][d].teleport(skull_loc, angle);
                }
            }
        }
    }
}
