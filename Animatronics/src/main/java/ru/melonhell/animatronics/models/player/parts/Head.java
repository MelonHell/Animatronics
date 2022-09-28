package ru.melonhell.animatronics.models.player.parts;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.math.Rotation;
import ru.melonhell.animatronics.models.simple.SkullModel;
import ru.melonhell.animatronics.models.stand.factory.ModelStandFactory;

@Getter
@Setter
public class Head implements IBodyPart {

    @Getter(AccessLevel.NONE)
    private final SkullModel skullModel;
    private Location location;
    private Rotation rotation;

    public Head(ModelStandFactory modelStandFactory, Location loc) {
        this(modelStandFactory, loc, Rotation.IDENTITY);
    }

    public Head(ModelStandFactory modelStandFactory, Location location, Rotation eulerAngle) {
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
