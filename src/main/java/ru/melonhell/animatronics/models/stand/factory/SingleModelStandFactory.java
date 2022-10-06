package ru.melonhell.animatronics.models.stand.factory;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import ru.melonhell.animatronics.models.stand.ModelStand;
import ru.melonhell.animatronics.models.stand.SingleModelStand;
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory;

@RequiredArgsConstructor
public class SingleModelStandFactory implements ModelStandFactory {
    private final PacketEntityFactory entityFactory;

    @Override
    public ModelStand create(Location location) {
        return new SingleModelStand(entityFactory, location);
    }
}
