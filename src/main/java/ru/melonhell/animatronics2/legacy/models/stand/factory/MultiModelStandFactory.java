package ru.melonhell.animatronics2.legacy.models.stand.factory;

import lombok.RequiredArgsConstructor;
import org.bukkit.Location;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.models.stand.ModelStand;
import ru.melonhell.animatronics2.legacy.models.stand.MultiModelStand;
import ru.melonhell.meloncore.entitylib.impl.packet.PacketEntityFactory;

@Component
@RequiredArgsConstructor
public class MultiModelStandFactory implements ModelStandFactory {
    private final PacketEntityFactory entityFactory;

    @Override
    public ModelStand create(Location location) {
        return new MultiModelStand(entityFactory, location);
    }
}
