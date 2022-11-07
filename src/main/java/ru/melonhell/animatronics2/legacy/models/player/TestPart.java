package ru.melonhell.animatronics2.legacy.models.player;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.math.MathShit;
import ru.melonhell.animatronics2.legacy.models.simple.ISkullModel;
import ru.melonhell.animatronics2.legacy.models.simple.MiniSkullModel;
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class TestPart {

    private final int sizeX;
    private final int sizeY;
    private final int sizeZ;
    private final Vector axis;
    private final ISkullModel[][][] skullModels;
    private final List<TestPart> attachments = new ArrayList<>();

    private Location location;
    private QuaternionRotation rotation;

    public TestPart(ModelStandFactory modelStandFactory, int sizeX, int sizeY, int sizeZ, Vector axis, Location location, QuaternionRotation rotation) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.sizeZ = sizeZ;
        this.axis = axis;
        this.skullModels = new MiniSkullModel[sizeX][sizeY][sizeZ];
        this.location = location;
        this.rotation = rotation;

        for (int w = 0; w < sizeX; w++) {
            for (int h = 0; h < sizeY; h++) {
                for (int d = 0; d < sizeZ; d++) {
                    skullModels[w][h][d] = new MiniSkullModel(modelStandFactory, getLoc(w, h, d), rotation);
                }
            }
        }
    }

    public void remove() {
        for (int w = 0; w < sizeX; w++) {
            for (int h = 0; h < sizeY; h++) {
                for (int d = 0; d < sizeZ; d++) {
                    skullModels[w][h][d].remove();
                }
            }
        }
    }

    private Location getLoc(int w, int h, int d) {
        double pos_x = w / 4f - 0.125f - axis.getX();
        double pos_y = h / 4f - 0.125f - axis.getY();
        double pos_z = d / 4f - 0.125f - axis.getZ();
        return location.clone().add(MathShit.polarRotate3D(pos_x, pos_y, pos_z, this.rotation));
    }

    public void update() {
        for (int w = 0; w < sizeX; w++) {
            for (int h = 0; h < sizeY; h++) {
                for (int d = 0; d < sizeZ; d++) {
                    skullModels[w][h][d].teleport(getLoc(w, h, d), rotation);
                }
            }
        }
    }

    public void setSkullTexture(int w, int h, int d, String texture) {
        skullModels[w][h][d].setTexture(texture);
    }
}
