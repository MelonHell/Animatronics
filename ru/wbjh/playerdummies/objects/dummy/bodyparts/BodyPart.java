package ru.wbjh.playerdummies.objects.dummy.bodyparts;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.funcs.PolarRotate;
import ru.wbjh.playerdummies.objects.dummy.MiniSkull;

public class BodyPart {
  public MiniSkull[][][] miniSkulls;
  
  Location location;
  
  EulerAngle eulerAngle;
  
  Location centerLocation;
  
  int[] skullsCount;
  
  public BodyPart(Location loc, Location center_loc, EulerAngle angle, int width, int height, int depth) {
    this.miniSkulls = new MiniSkull[width][height][depth];
    this.location = loc;
    this.eulerAngle = angle;
    this.centerLocation = center_loc;
    this.skullsCount = new int[] { width, height, depth };
    for (int w = 0; w < width; w++) {
      for (int h = 0; h < height; h++) {
        for (int d = 0; d < depth; d++) {
          double pos_x = (w / 4.0F - width / 8.0F + 0.125F) - center_loc.getX();
          double pos_y = (h / 4.0F - height / 8.0F + 0.125F) - center_loc.getY();
          double pos_z = (d / 4.0F - depth / 8.0F + 0.125F) - center_loc.getZ();
          Location skull_loc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), pos_x, pos_y, pos_z), angle).add(loc);
          this.miniSkulls[w][h][d] = new MiniSkull(skull_loc, angle);
        } 
      } 
    } 
  }
  
  public void remove() {
    for (int w = 0; w < this.skullsCount[0]; w++) {
      for (int h = 0; h < this.skullsCount[1]; h++) {
        for (int d = 0; d < this.skullsCount[2]; d++)
          this.miniSkulls[w][h][d].remove(); 
      } 
    } 
  }
  
  public void move(Location loc, EulerAngle angle) {
    for (int w = 0; w < this.skullsCount[0]; w++) {
      for (int h = 0; h < this.skullsCount[1]; h++) {
        for (int d = 0; d < this.skullsCount[2]; d++) {
          double pos_x = (w / 4.0F - this.skullsCount[0] / 8.0F + 0.125F) - this.centerLocation.getX();
          double pos_y = (h / 4.0F - this.skullsCount[1] / 8.0F + 0.125F) - this.centerLocation.getY();
          double pos_z = (d / 4.0F - this.skullsCount[2] / 8.0F + 0.125F) - this.centerLocation.getZ();
          Location skull_loc = PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), pos_x, pos_y, pos_z), angle).add(loc);
          this.miniSkulls[w][h][d].move(skull_loc, angle);
        } 
      } 
    } 
  }
}
