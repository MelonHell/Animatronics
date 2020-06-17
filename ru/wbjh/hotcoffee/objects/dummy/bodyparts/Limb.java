package ru.wbjh.hotcoffee.objects.dummy.bodyparts;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import ru.wbjh.hotcoffee.funcs.PolarRotate;
import ru.wbjh.hotcoffee.objects.dummy.MiniSkull;

public class Limb {
  public MiniSkull[] miniSkulls;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  Location centerLocation;
  
  boolean isRight;
  
  double bendAngle;
  
  public Limb(Location loc, Location center_loc, EulerAngle angle, double bend, boolean is_right) {
    this.miniSkulls = new MiniSkull[4];
    this.location = loc;
    this.eulerAngle = angle;
    this.centerLocation = center_loc;
    this.isRight = is_right;
    this.bendAngle = bend;
    int h;
    for (h = 0; h < 2; h++) {
      double pos_y, pos_z, pos_x = -center_loc.getX() + 0.001D * (is_right ? true : -1);
      if (h == 0) {
        pos_y = (h - Math.cos(bend) + 1.0D) / 4.0D - 0.25D - center_loc.getY();
        pos_z = -Math.sin(bend) / 4.0D - center_loc.getZ() + 0.001D;
      } else {
        pos_y = (h / 4.0F - 0.25F) - center_loc.getY();
        pos_z = -center_loc.getZ() + 0.001D;
      } 
      Location skull_loc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), pos_x, pos_y, pos_z), angle).add(loc);
      this.miniSkulls[h] = new MiniSkull(skull_loc, angle.add(bend, 0.0D, 0.0D));
    } 
    for (h = 2; h < 4; h++) {
      double pos_x = -center_loc.getX();
      double pos_y = (h / 4.0F - 0.5F) - center_loc.getY();
      double pos_z = -center_loc.getZ();
      Location skull_loc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), pos_x, pos_y, pos_z), angle).add(loc);
      this.miniSkulls[h] = new MiniSkull(skull_loc, angle);
    } 
  }
  
  public void remove() {
    for (int h = 0; h < 4; h++)
      this.miniSkulls[h].remove(); 
  }
  
  public void move(Location loc, EulerAngle angle, double bend) {
    this.location = loc;
    this.eulerAngle = angle;
    this.bendAngle = bend;
    int h;
    for (h = 0; h < 2; h++) {
      double pos_y, pos_z, pos_x = -this.centerLocation.getX() + 0.001D * (this.isRight ? true : -1);
      if (h == 0) {
        pos_y = (h - Math.cos(bend) + 1.0D) / 4.0D - 0.25D - this.centerLocation.getY();
        pos_z = -Math.sin(bend) / 4.0D - this.centerLocation.getZ() + 0.001D;
      } else {
        pos_y = (h / 4.0F - 0.25F) - this.centerLocation.getY();
        pos_z = -this.centerLocation.getZ() + 0.001D;
      } 
      Location skull_loc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), pos_x, pos_y, pos_z), angle).add(loc);
      this.miniSkulls[h].move(skull_loc, angle.add(bend, 0.0D, 0.0D));
    } 
    for (h = 2; h < 4; h++) {
      double pos_x = -this.centerLocation.getX();
      double pos_y = (h / 4.0F - 0.5F) - this.centerLocation.getY();
      double pos_z = -this.centerLocation.getZ();
      Location skull_loc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), pos_x, pos_y, pos_z), angle).add(loc);
      this.miniSkulls[h].move(skull_loc, angle);
    } 
  }
  
  public void move(EulerAngle angle, double bend) {
    this.eulerAngle = angle;
    this.bendAngle = bend;
    int h;
    for (h = 0; h < 2; h++)
      this.miniSkulls[h].move(angle.add(bend, 0.0D, 0.0D)); 
    for (h = 2; h < 4; h++)
      this.miniSkulls[h].move(angle); 
  }
}
