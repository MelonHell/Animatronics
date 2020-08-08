package ru.wbjh.playerdummies.objects;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;

public class StandPos {
  public Location loc;
  
  public EulerAngle angle;
  
  public StandPos(Location teleport, EulerAngle armPose) {
    this.loc = teleport;
    this.angle = armPose;
  }
}
