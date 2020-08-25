package ru.wbjh.playerdummies.objects.dummy;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.animations.Animations;
import ru.wbjh.playerdummies.callbacks.AnimationCallback;
import ru.wbjh.playerdummies.funcs.PolarRotate;
import ru.wbjh.playerdummies.objects.dummy.bodyparts.BodyPart;
import ru.wbjh.playerdummies.objects.dummy.bodyparts.Dick;
import ru.wbjh.playerdummies.objects.dummy.bodyparts.Head;
import ru.wbjh.playerdummies.skingenerator.SkinGenerator;

public class Dummy {
  public boolean has_dick;
  
  public Location location;
  
  public EulerAngle eulerAngle;
  
  public Head head;
  
  public BodyPart body;
  
  public BodyPart leftLeg;
  
  public BodyPart rightLeg;
  
  public BodyPart leftArm;
  
  public BodyPart rightArm;
  
  public Dick dick;
  
  public EulerAngle headPose;
  
  public EulerAngle bodyPose;
  
  public EulerAngle leftLegPose;
  
  public EulerAngle rightLegPose;
  
  public EulerAngle leftArmPose;
  
  public EulerAngle rightArmPose;
  
  public EulerAngle dickPose;
  
  public String skinName;
  
  public Dummy(Location loc, EulerAngle angle) {
    construct(loc, angle, false);
  }
  
  public Dummy(Location loc) {
    construct(loc, new EulerAngle(0.0D, 0.0D, 0.0D), false);
  }
  
  public Dummy(Location loc, EulerAngle angle, boolean has_dick) {
    construct(loc, angle, has_dick);
  }
  
  public Dummy(Location loc, boolean has_dick) {
    construct(loc, new EulerAngle(0.0D, 0.0D, 0.0D), has_dick);
  }
  
  private void construct(Location loc, EulerAngle angle, boolean has_dick) {
    this.location = loc;
    this.eulerAngle = angle;
    this.has_dick = has_dick;
    this.head = new Head(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, 1.5D, 0.0D), angle).add(loc), angle);
    this.body = new BodyPart(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, 1.5D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.375D, 0.0D), angle, 2, 3, 1);
    this.leftLeg = new BodyPart(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.125D, 0.75D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.375D, 0.0D), angle, 1, 3, 1);
    this.rightLeg = new BodyPart(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.125D, 0.75D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.375D, 0.0D), angle, 1, 3, 1);
    this.leftArm = new BodyPart(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.375D, 1.375D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.25D, 0.0D), angle, 1, 3, 1);
    this.rightArm = new BodyPart(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.375D, 1.375D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.25D, 0.0D), angle, 1, 3, 1);
    if (has_dick)
      this.dick = new Dick(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, 0.75D, 0.0D), angle).add(loc), angle); 
  }
  
  public void remove() {
    this.head.remove();
    this.body.remove();
    this.leftLeg.remove();
    this.rightLeg.remove();
    this.leftArm.remove();
    this.rightArm.remove();
    if (this.dick != null)
      this.dick.remove(); 
  }
  
  public void move(Location loc, EulerAngle angle) {
    this.location = loc;
    this.eulerAngle = angle;
    this.head.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, 1.5D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.headPose, this.eulerAngle));
    this.body.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, 1.5D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.bodyPose, this.eulerAngle));
    this.leftLeg.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.125D, 0.75D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.leftLegPose, this.eulerAngle));
    this.rightLeg.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.125D, 0.75D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.rightLegPose, this.eulerAngle));
    this.leftArm.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.375D, 1.375D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.leftArmPose, this.eulerAngle));
    this.rightArm.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.375D, 1.375D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.rightArmPose, this.eulerAngle));
    this.dick.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, 0.75D, 0.0D), this.eulerAngle).add(loc), PolarRotate.angleSum(this.dickPose, this.eulerAngle));
  }
  
  public void setHeadPose(EulerAngle angle) {
    this.headPose = angle;
    this.head.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.0D, 1.5D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
  }
  
  public void setBodyPose(EulerAngle angle) {
    this.bodyPose = angle;
    this.body.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.0D, 1.5D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
  }
  
  public void setLeftLegPose(EulerAngle angle) {
    this.leftLegPose = angle;
    this.leftLeg.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.125D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
  }
  
  public void setRightLegPose(EulerAngle angle) {
    this.rightLegPose = angle;
    this.rightLeg.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), -0.125D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
  }
  
  public void setLeftArmPose(EulerAngle angle) {
    this.leftArmPose = angle;
    this.leftArm.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.375D, 1.375D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
  }
  
  public void setRightArmPose(EulerAngle angle) {
    this.rightArmPose = angle;
    this.rightArm.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), -0.375D, 1.375D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
  }
  
  public void setDickPose(EulerAngle angle) {
    if (this.dick != null) {
      this.dickPose = angle;
      this.dick.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.0D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
    } 
  }
  
  public void setSkin(String skin_name) {
    this.skinName = skin_name;
    SkinGenerator.loadSkin(skin_name, this);
  }
  
  public void setSkin(String skin_name, String customHead) {
    this.skinName = skin_name;
    SkinGenerator.loadSkin(skin_name, this, customHead);
  }
  
  public void runAnimation(FileConfiguration fc, int id, double rotation, int repeats, AnimationCallback callback) {
    (new Animations()).runAnimation(fc, id, this, rotation, repeats, callback);
  }
}
