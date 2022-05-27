package ru.melonhell.animatronics.models.player.parts;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.apache.commons.math3.geometry.euclidean.threed.Rotation;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.models.simple.SkullModel;
import ru.spliterash.splib.packetStand.domain.PacketStandGroup;

@Getter
@Setter
public class Head implements IBodyPart {

    @Getter(AccessLevel.NONE)
    private final SkullModel skullModel;
    private Location location;
    private Rotation rotation;

    public Head(PacketStandGroup standGroup, Location loc) {
        this(standGroup, loc, Rotation.IDENTITY);
    }

    public Head(PacketStandGroup standGroup, Location location, Rotation eulerAngle) {
        this.location = location;
        this.rotation = eulerAngle;
        skullModel = new SkullModel(standGroup, location, eulerAngle);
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
