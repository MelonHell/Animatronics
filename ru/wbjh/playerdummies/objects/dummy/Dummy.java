package ru.wbjh.playerdummies.objects.dummy;

import org.bukkit.Location;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.animations.Animations;
import ru.wbjh.playerdummies.callbacks.AnimationCallback;
import ru.wbjh.playerdummies.funcs.PolarRotate;
import ru.wbjh.playerdummies.objects.dummy.bodyparts.BodyPart;
import ru.wbjh.playerdummies.objects.dummy.bodyparts.Dick;
import ru.wbjh.playerdummies.skingenerator.SkinGenerator;

public class Dummy {
  public boolean has_dick;
  
  public Location location;
  
  public EulerAngle eulerAngle;
  
  public BodyPart head;
  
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
    this.head = new BodyPart(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.0D, 1.5D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, -0.25D, 0.0D), angle, 2, 2, 2);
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
  
  public void setHeadPose(EulerAngle angle, boolean teleport) {
    this.headPose = angle;
    if (teleport) {
      this.head.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.0D, 1.5D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
    } else {
      this.head.move(PolarRotate.angleSum(angle, this.eulerAngle));
    } 
  }
  
  public void setBodyPose(EulerAngle angle, boolean teleport) {
    this.bodyPose = angle;
    if (teleport) {
      this.body.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.0D, 1.5D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
    } else {
      this.body.move(PolarRotate.angleSum(angle, this.eulerAngle));
    } 
  }
  
  public void setLeftLegPose(EulerAngle angle, boolean teleport) {
    this.leftLegPose = angle;
    if (teleport) {
      this.leftLeg.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.125D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
    } else {
      this.leftLeg.move(PolarRotate.angleSum(angle, this.eulerAngle));
    } 
  }
  
  public void setRightLegPose(EulerAngle angle, boolean teleport) {
    this.rightLegPose = angle;
    if (teleport) {
      this.rightLeg.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), -0.125D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
    } else {
      this.rightLeg.move(PolarRotate.angleSum(angle, this.eulerAngle));
    } 
  }
  
  public void setLeftArmPose(EulerAngle angle, boolean teleport) {
    this.leftArmPose = angle;
    if (teleport) {
      this.leftArm.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.375D, 1.375D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
    } else {
      this.leftArm.move(PolarRotate.angleSum(angle, this.eulerAngle));
    } 
  }
  
  public void setRightArmPose(EulerAngle angle, boolean teleport) {
    this.rightArmPose = angle;
    if (teleport) {
      this.rightArm.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), -0.375D, 1.375D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
    } else {
      this.rightArm.move(PolarRotate.angleSum(angle, this.eulerAngle));
    } 
  }
  
  public void setDickPose(EulerAngle angle, boolean teleport) {
    if (this.dick != null) {
      this.dickPose = angle;
      if (teleport) {
        this.dick.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.0D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle));
      } else {
        this.dick.move(PolarRotate.angleSum(angle, this.eulerAngle));
      } 
    } 
  }
  
  public void setSkin(String skin_name) {
    this.skinName = skin_name;
    SkinGenerator.loadSkin(skin_name, this);
  }
  
  public void runAnimation(FileConfiguration fc, int id, double rotation, int repeats, AnimationCallback callback) {
    (new Animations()).runAnimation(fc, id, this, rotation, repeats, callback);
  }
  
  public void hide(boolean isHidden) {
    this.head.hide(isHidden);
    this.body.hide(isHidden);
    this.leftLeg.hide(isHidden);
    this.rightLeg.hide(isHidden);
    this.leftArm.hide(isHidden);
    this.rightArm.hide(isHidden);
    if (this.dick != null)
      this.dick.hide(isHidden); 
  }
}
