package ru.wbjh.hotcoffee.objects.dummy;

import org.bukkit.Location;
import org.bukkit.util.EulerAngle;
import ru.wbjh.hotcoffee.animations.Animations;
import ru.wbjh.hotcoffee.callbacks.AnimationCallback;
import ru.wbjh.hotcoffee.funcs.PolarRotate;
import ru.wbjh.hotcoffee.objects.dummy.bodyparts.BodyPart;
import ru.wbjh.hotcoffee.objects.dummy.bodyparts.Dick;
import ru.wbjh.hotcoffee.objects.dummy.bodyparts.Limb;
import ru.wbjh.hotcoffee.skingenerator.SkinGenerator;

public class Dummy {
  boolean has_dick;
  
  public Location location;
  
  public EulerAngle eulerAngle;
  
  public BodyPart head;
  
  public BodyPart body;
  
  public Limb leftLeg;
  
  public Limb rightLeg;
  
  public Limb leftArm;
  
  public Limb rightArm;
  
  public Dick dick;
  
  public EulerAngle headPose;
  
  public EulerAngle bodyPose;
  
  public EulerAngle leftLegPose;
  
  public EulerAngle rightLegPose;
  
  public EulerAngle leftArmPose;
  
  public EulerAngle rightArmPose;
  
  public EulerAngle dickPose;
  
  public double leftLegBend;
  
  public double rightLegBend;
  
  public double leftArmBend;
  
  public double rightArmBend;
  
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
    this.leftLeg = new Limb(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.125D, 0.75D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.375D, 0.0D), angle, 0.0D, false);
    this.rightLeg = new Limb(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.125D, 0.75D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.375D, 0.0D), angle, 0.0D, true);
    this.leftArm = new Limb(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.375D, 1.375D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.25D, 0.0D), angle, 0.0D, false);
    this.rightArm = new Limb(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.375D, 1.375D, 0.0D), angle).add(loc), new Location(loc.getWorld(), 0.0D, 0.25D, 0.0D), angle, 0.0D, true);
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
    this.leftLeg.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.125D, 0.75D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.leftLegPose, this.eulerAngle), this.leftLegBend);
    this.rightLeg.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.125D, 0.75D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.rightLegPose, this.eulerAngle), this.rightLegBend);
    this.leftArm.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), 0.375D, 1.375D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.leftArmPose, this.eulerAngle), this.leftArmBend);
    this.rightArm.move(PolarRotate.polar_rotate_3d(new Location(loc.getWorld(), -0.375D, 1.375D, 0.0D), angle).add(loc), PolarRotate.angleSum(this.rightArmPose, this.eulerAngle), this.rightArmBend);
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
  
  public void setLeftLegPose(EulerAngle angle, double bend, boolean teleport) {
    this.leftLegPose = angle;
    this.leftLegBend = bend;
    if (teleport) {
      this.leftLeg.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.125D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle), bend);
    } else {
      this.leftLeg.move(PolarRotate.angleSum(angle, this.eulerAngle), bend);
    } 
  }
  
  public void setRightLegPose(EulerAngle angle, double bend, boolean teleport) {
    this.rightLegPose = angle;
    this.rightLegBend = bend;
    if (teleport) {
      this.rightLeg.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), -0.125D, 0.75D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle), bend);
    } else {
      this.rightLeg.move(PolarRotate.angleSum(angle, this.eulerAngle), bend);
    } 
  }
  
  public void setLeftArmPose(EulerAngle angle, double bend, boolean teleport) {
    this.leftArmPose = angle;
    this.leftArmBend = bend;
    if (teleport) {
      this.leftArm.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), 0.375D, 1.375D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle), bend);
    } else {
      this.leftArm.move(PolarRotate.angleSum(angle, this.eulerAngle), bend);
    } 
  }
  
  public void setRightArmPose(EulerAngle angle, double bend, boolean teleport) {
    this.rightArmPose = angle;
    this.rightArmBend = bend;
    if (teleport) {
      this.rightArm.move(PolarRotate.polar_rotate_3d(new Location(this.location.getWorld(), -0.375D, 1.375D, 0.0D), this.eulerAngle).add(this.location), PolarRotate.angleSum(angle, this.eulerAngle), bend);
    } else {
      this.rightArm.move(PolarRotate.angleSum(angle, this.eulerAngle), bend);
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
    SkinGenerator.loadSkin(skin_name, this);
  }
  
  public void runAnimation(String name, int id, double rotation, int repeats, AnimationCallback callback) {
    (new Animations()).runAnimation(name, id, this, rotation, repeats, callback);
  }
}
