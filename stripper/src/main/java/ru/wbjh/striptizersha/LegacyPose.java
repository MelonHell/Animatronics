//package ru.wbjh.striptizersha;
//
//import org.bukkit.Location;
//import org.bukkit.configuration.file.FileConfiguration;
//import org.bukkit.util.EulerAngle;
//import org.bukkit.util.Vector;
//import ru.melonhell.animatronics.models.player.PlayerModel;
//import ru.melonhell.animatronics.models.pose.PlayerModelPose;
//import ru.melonhell.animatronics.utils.MathShit;
//
//public class LegacyPose {
//    public EulerAngle dummy;
//    public EulerAngle head;
//    public EulerAngle body;
//    public EulerAngle leftLeg;
//    public EulerAngle rightLeg;
//    public EulerAngle leftArm;
//    public EulerAngle rightArm;
//    public EulerAngle dick;
//    public double pos_x;
//    public double pos_y;
//    public double pos_z;
//
//    public LegacyPose(FileConfiguration fileConfiguration, int id) {
//
//        pos_x = fileConfiguration.getDouble("poses." + id + "." + "position" + ".x") / 16f;
//        pos_y = fileConfiguration.getDouble("poses." + id + "." + "position" + ".y") / 16f;
//        pos_z = fileConfiguration.getDouble("poses." + id + "." + "position" + ".z") / 16f;
//
//        String[] limbs = {"head", "body", "leftLeg", "rightLeg", "leftArm", "rightArm", "dummy", "dick"};
//        for (String limbName : limbs) {
//            double x = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".x"));
//            double y = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".y"));
//            double z = Math.toRadians(fileConfiguration.getDouble("poses." + id + "." + limbName + ".z"));
//            EulerAngle angle;
//            angle = new EulerAngle(x, -y, z);
//            switch (limbName) {
//                case "dummy":
//                    dummy = angle;
//                    break;
//                case "head":
//                    head = angle;
//                    break;
//                case "body":
//                    body = angle;
//                    break;
//                case "leftLeg":
//                    leftLeg = angle;
//                    break;
//                case "rightLeg":
//                    rightLeg = angle;
//                    break;
//                case "leftArm":
//                    leftArm = angle;
//                    break;
//                case "rightArm":
//                    rightArm = angle;
//                    break;
//                case "dick":
//                    dick = angle;
//                    break;
//            }
//        }
//    }
//
//    public LegacyPose(LegacyPose legacyPose1, LegacyPose legacyPose2, Double value) {
//        dummy = MathShit.average(legacyPose1.dummy, legacyPose2.dummy, value);
//        head = MathShit.average(legacyPose1.head, legacyPose2.head, value);
//        body = MathShit.average(legacyPose1.body, legacyPose2.body, value);
//        leftLeg = MathShit.average(legacyPose1.leftLeg, legacyPose2.leftLeg, value);
//        rightLeg = MathShit.average(legacyPose1.rightLeg, legacyPose2.rightLeg, value);
//        leftArm = MathShit.average(legacyPose1.leftArm, legacyPose2.leftArm, value);
//        rightArm = MathShit.average(legacyPose1.rightArm, legacyPose2.rightArm, value);
//        dick = MathShit.average(legacyPose1.dick, legacyPose2.dick, value);
//
//        pos_x = legacyPose1.pos_x + (legacyPose2.pos_x - legacyPose1.pos_x) * value;
//        pos_y = legacyPose1.pos_y + (legacyPose2.pos_y - legacyPose1.pos_y) * value;
//        pos_z = legacyPose1.pos_z + (legacyPose2.pos_z - legacyPose1.pos_z) * value;
//    }
//
//    public void load(PlayerModel dummy, Location location) {
//        PlayerModelPose pose = new PlayerModelPose();
//        pose.setCharPos(new Vector(pos_x, pos_y, pos_z));
//        pose.setCharRot(new EulerAngle(this.dummy.getX(), this.dummy.getY(), -this.dummy.getZ()));
//        pose.setHeadRot(new EulerAngle(head.getX(), head.getY(), -head.getZ()));
//        pose.setBodyRot(new EulerAngle(body.getX(), body.getY(), -body.getZ()));
//        pose.setLLegRot(new EulerAngle(leftLeg.getX(), leftLeg.getY(), -leftLeg.getZ()));
//        pose.setRLegRot(new EulerAngle(rightLeg.getX(), rightLeg.getY(), -rightLeg.getZ()));
//        pose.setLArmRot(new EulerAngle(leftArm.getX(), leftArm.getY(), -leftArm.getZ()));
//        pose.setRArmRot(new EulerAngle(rightArm.getX(), rightArm.getY(), -rightArm.getZ()));
//        dummy.loadPose(pose, location);
//    }
//}