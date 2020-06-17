package ru.wbjh.hotcoffee.animations;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;

public class Pose {
  public EulerAngle dummy;
  
  public EulerAngle head;
  
  public EulerAngle body;
  
  public EulerAngle leftLeg;
  
  public EulerAngle rightLeg;
  
  public EulerAngle leftArm;
  
  public EulerAngle rightArm;
  
  public EulerAngle dick;
  
  public double pos_x;
  
  public double pos_y;
  
  public double pos_z;
  
  public double leftLegBend;
  
  public double rightLegBend;
  
  public double leftArmBend;
  
  public double rightArmBend;
  
  public Pose(FileConfiguration fileConfiguration, int id) {
    this.pos_x = fileConfiguration.getDouble("poses." + id + ".position.x") / 16.0D;
    this.pos_y = fileConfiguration.getDouble("poses." + id + ".position.y") / 16.0D;
    this.pos_z = fileConfiguration.getDouble("poses." + id + ".position.z") / 16.0D;
    String[] limbs = { "head", "body", "leftLeg", "rightLeg", "leftArm", "rightArm", "dummy", "dick" };
    for (String limbName : limbs) {
      double x = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".x"));
      double y = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".y"));
      double z = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".z"));
      double bend = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".bend"));
      EulerAngle angle = null;
      angle = new EulerAngle(x, -y, z);
      switch (limbName) {
        case "dummy":
          this.dummy = angle;
          break;
        case "head":
          this.head = angle;
          break;
        case "body":
          this.body = angle;
          break;
        case "leftLeg":
          this.leftLeg = angle;
          this.leftLegBend = bend;
          break;
        case "rightLeg":
          this.rightLeg = angle;
          this.rightLegBend = bend;
          break;
        case "leftArm":
          this.leftArm = angle;
          this.leftArmBend = -bend;
          break;
        case "rightArm":
          this.rightArm = angle;
          this.rightArmBend = -bend;
          break;
        case "dick":
          this.dick = angle;
          break;
      } 
    } 
  }
  
  public Pose(Pose pose1, Pose pose2, Double value) {
    this.dummy = getAngle(pose1.dummy, pose2.dummy, value);
    this.head = getAngle(pose1.head, pose2.head, value);
    this.body = getAngle(pose1.body, pose2.body, value);
    this.leftLeg = getAngle(pose1.leftLeg, pose2.leftLeg, value);
    this.rightLeg = getAngle(pose1.rightLeg, pose2.rightLeg, value);
    this.leftArm = getAngle(pose1.leftArm, pose2.leftArm, value);
    this.rightArm = getAngle(pose1.rightArm, pose2.rightArm, value);
    this.dick = getAngle(pose1.dick, pose2.dick, value);
    pose1.leftLegBend += (pose2.leftLegBend - pose1.leftLegBend) * value.doubleValue();
    pose1.rightLegBend += (pose2.rightLegBend - pose1.rightLegBend) * value.doubleValue();
    pose1.leftArmBend += (pose2.leftArmBend - pose1.leftArmBend) * value.doubleValue();
    pose1.rightArmBend += (pose2.rightArmBend - pose1.rightArmBend) * value.doubleValue();
    pose1.pos_x += (pose2.pos_x - pose1.pos_x) * value.doubleValue();
    pose1.pos_y += (pose2.pos_y - pose1.pos_y) * value.doubleValue();
    pose1.pos_z += (pose2.pos_z - pose1.pos_z) * value.doubleValue();
  }
  
  private EulerAngle getAngle(EulerAngle angle1, EulerAngle angle2, Double value) {
    Double x = Double.valueOf(angle1.getX() + (angle2.getX() - angle1.getX()) * value.doubleValue());
    Double y = Double.valueOf(angle1.getY() + (angle2.getY() - angle1.getY()) * value.doubleValue());
    Double z = Double.valueOf(angle1.getZ() + (angle2.getZ() - angle1.getZ()) * value.doubleValue());
    return new EulerAngle(x.doubleValue(), y.doubleValue(), z.doubleValue());
  }
}
