package ru.wbjh.playerdummies.objects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.util.EulerAngle;

@Getter
@Setter
@AllArgsConstructor
public class StandPos {
	Location location;
	EulerAngle rotation;
}
