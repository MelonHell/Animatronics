package ru.melonhell.animatronics2.legacy.models.player.parts;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.models.simple.SkullModel;
import ru.melonhell.animatronics2.legacy.models.stand.factory.ModelStandFactory;

@Getter
@Setter
public class Head implements IBodyPart {

    @Getter(AccessLevel.NONE)
    private final SkullModel skullModel;
    private Location location;
    private QuaternionRotation rotation;

    public Head(ModelStandFactory modelStandFactory, Location loc) {
        this(modelStandFactory, loc, QuaternionRotation.identity());
    }

    public Head(ModelStandFactory modelStandFactory, Location location, QuaternionRotation eulerAngle) {
        this.location = location;
        this.rotation = eulerAngle;
        skullModel = new SkullModel(modelStandFactory, location, eulerAngle);
    }


    public void update() {
        skullModel.teleport(location, rotation);
    }

    @Override
    public Vector getAxis() {
        return new Vector();
    }

    @Override
    public void setAxis(Vector axis) {

    }

    public void remove() {
        skullModel.remove();
    }

    public void setTexture(String texture) {
        skullModel.setTexture(texture);
    }
}
