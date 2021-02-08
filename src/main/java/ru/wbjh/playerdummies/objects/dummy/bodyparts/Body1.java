//package ru.wbjh.playerdummies.objects.dummy.bodyparts;
//
//import lombok.Getter;
//import lombok.Setter;
//import org.bukkit.Location;
//import org.bukkit.util.EulerAngle;
//import org.bukkit.util.Vector;
//import ru.wbjh.playerdummies.funcs.MathShit;
//
//@Getter
//@Setter
//public class Body {
//
////    Location location;
////    EulerAngle rotation;
//
//    BodyPart body;
//
//    Head head;
//    Limb leftArm;
//    Limb rightArm;
//
//    EulerAngle headPose;
//    EulerAngle leftArmPose;
//    EulerAngle rightArmPose;
//
//    public Body(Location location, EulerAngle rotation) {
//        construct(location, rotation);
//    }
//
//    private void construct(Location location, EulerAngle rotation) {
////        this.location = location;
////        this.rotation = rotation;
//
//        head		= new Head(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), rotation);
//        body		= new BodyPart(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), new Vector(0, 0.375, 0), rotation, 2, 3, 1);
//        leftArm 	= new Limb(location.clone().add(MathShit.polarRotate3D(0.375, 0.625, 0, rotation)), new Vector(0, 0.25, 0), rotation);
//        rightArm	= new Limb(location.clone().add(MathShit.polarRotate3D(-0.375, 0.625, 0, rotation)), new Vector(0, 0.25, 0), rotation);
//    }
//
//    public void remove() {
//        head.remove();
//        body.remove();
//        leftArm.remove();
//        rightArm.remove();
//    }
//    public void move(Location location, EulerAngle rotation) {
//        body.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), rotation);
//        if (headPose != null) head.move(location.clone().add(MathShit.polarRotate3D(0, 0.75, 0, rotation)), MathShit.sum(headPose, rotation));
//        if (leftArmPose != null) leftArm.move(location.clone().add(MathShit.polarRotate3D(0.375, 0.625, 0, rotation)), MathShit.sum(leftArmPose, rotation));
//        if (rightArmPose != null) rightArm.move(location.clone().add(MathShit.polarRotate3D(-0.375, 0.625, 0, rotation)), MathShit.sum(rightArmPose, rotation));
//    }
//}
