package ru.melonhell.playerdummies.models.player.parts;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.meloncore.utils.HeadUtils;
import ru.melonhell.packetstandlib.armorstands.IPacketStand;
import ru.melonhell.packetstandlib.armorstands.MultiArmorStand;
import ru.melonhell.packetstandlib.model.Model;
import ru.melonhell.playerdummies.models.simple.SkullModel;

@Getter
@Setter
public class Head implements IBodyPart {

    @Getter(AccessLevel.NONE)
    private final SkullModel skullModel;
    private Location location;
    private EulerAngle rotation;

    public Head(Model model, Location loc) {
        this(model, loc, new EulerAngle(0, 0, 0));
    }

    public Head(Model model, Location location, EulerAngle eulerAngle) {
        this.location = location;
        this.rotation = eulerAngle;
        skullModel = new SkullModel(model, location, eulerAngle);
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
