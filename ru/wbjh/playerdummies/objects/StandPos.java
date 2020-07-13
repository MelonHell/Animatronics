package ru.wbjh.playerdummies.objects;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;

public class StandPos {
  public Location loc;
  
  public EulerAngle angle;
  
  public float rot;
  
  public StandPos(Location teleport, EulerAngle armPose, float rot_s) {
    this.loc = teleport;
    this.angle = armPose;
    this.rot = rot_s;
  }
  
  public StandPos(EulerAngle armPose, float rot_s) {
    this.angle = armPose;
    this.rot = rot_s;
  }
}
