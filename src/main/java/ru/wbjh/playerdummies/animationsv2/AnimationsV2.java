package ru.wbjh.playerdummies.animationsv2;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.funcs.MathShit;
import ru.wbjh.playerdummies.funcs.Scheduler;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

import java.util.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AnimationsV2 {

    List<Dummy> dummies;
    FileConfiguration fc;
    Location location;
    double yaw;

    public static Dummy testDummy;

    public static void test123() {
        World world = Bukkit.getWorld("world_spawn");
        Location location = new Location(world, 8.0, 74.0, 0.0);
        testDummy = new Dummy(location);
        //testDummy.setSkin("striptizersha_hd");
        testDummy.setSkin("f91af259ab6379ae152eac7c4960e9222b70bd296e7250d1daaa683258b6ad10");
        FileConfiguration fc = Main.configManager.get(null, "testanim_mi");
        AnimationsV2 anim = new AnimationsV2(Arrays.asList(new Dummy[]{testDummy}.clone()), fc, location, 0);
        anim.testRun(150, 1, testDummy::remove);
        //anim.testRun2(1000, 2, testDummy::remove);
    }

    public void testRun2(int frames, int speed, Runnable runnable) {
        for (int i = 0; i < frames; i+=speed) {
            Scheduler.delayed(() -> {
                fc = Main.configManager.get(null, "debug");
                loadFrame(0);
                //Bukkit.getLogger().info(dummies.get(0) + "");
            }, i * speed);
        }
    }

    public void testRun(int frames, int speed, Runnable runnable) {
        for (int i = 0; i < frames; i+=speed) {
            int finalI = i;
            Scheduler.delayed(() -> {
                loadFrame(finalI);
                Bukkit.getLogger().info("frame: " + finalI);
                //Bukkit.getLogger().info(dummies.get(0) + "");
            }, i * speed);
        }
        Scheduler.delayed(runnable, frames * speed);
    }

    public void loadFrame(int frame) {
        for (int i = 0; i < dummies.size(); i++) {
            PoseV2 pose = getPose(i, frame);
            dummies.get(i).loadPoseV2(pose, location, yaw);
        }
    }

    PoseV2 getPose(int standId, int frame) {
        PoseV2 pose = new PoseV2();

        Keyframe keyframe;

        keyframe = getKeyframe(standId, "char", frame);
        if (keyframe != null) {
            pose.setCharPos(keyframe.getPos());
            pose.setCharRot(keyframe.getRot());
        }

        keyframe = getKeyframe(standId, "head", frame);
        if (keyframe != null) {
            pose.setHeadPos(keyframe.getPos());
            pose.setHeadRot(keyframe.getRot());
        }

        keyframe = getKeyframe(standId, "body", frame);
        if (keyframe != null) {
            pose.setBodyPos(keyframe.getPos());
            pose.setBodyRot(keyframe.getRot());
            pose.setBodyBend(keyframe.getBend());
        }

        keyframe = getKeyframe(standId, "lLeg", frame);
        if (keyframe != null) {
            pose.setLLegPos(keyframe.getPos());
            pose.setLLegRot(keyframe.getRot());
            pose.setLLegBend(keyframe.getBend());
        }

        keyframe = getKeyframe(standId, "rLeg", frame);
        if (keyframe != null) {
            pose.setRLegPos(keyframe.getPos());
            pose.setRLegRot(keyframe.getRot());
            pose.setRLegBend(keyframe.getBend());
        }

        keyframe = getKeyframe(standId, "lArm", frame);
        if (keyframe != null) {
            pose.setLArmPos(keyframe.getPos());
            pose.setLArmRot(keyframe.getRot());
            pose.setLArmBend(keyframe.getBend());
        }

        keyframe = getKeyframe(standId, "rArm", frame);
        if (keyframe != null) {
            pose.setRArmPos(keyframe.getPos());
            pose.setRArmRot(keyframe.getRot());
            pose.setRArmBend(keyframe.getBend());
        }

        keyframe = getKeyframe(standId, "dick", frame);
        if (keyframe != null)
            pose.setDickRot(keyframe.getRot());


//        pose.setCharPos(getPartPos(standId, "dummyPos", frame));
//        pose.setCharRot(getPartRot(standId, "dummyRot", frame));
//        pose.setHeadRot(getPartRot(standId, "headRot", frame));
//        pose.setBodyRot(getPartRot(standId, "bodyRot", frame));
//        pose.setLLegRot(getPartRot(standId, "leftLegRot", frame));
//        pose.setRLegRot(getPartRot(standId, "rightLegRot", frame));
//        pose.setLArmRot(getPartRot(standId, "leftArmRot", frame));
//        pose.setRArmRot(getPartRot(standId, "rightArmRot", frame));
//        pose.setDickRot(getPartRot(standId, "dickRot", frame));
        return pose;
    }

//    Vector getPartPos(int standId, String bodyPart, int frame) {
//        double x = getVar(standId, bodyPart, "x", frame);
//        double y = getVar(standId, bodyPart, "y", frame);
//        double z = getVar(standId, bodyPart, "z", frame);
////        if (x == null || y == null || z == null) {
////            //Bukkit.getLogger().info(bodyPart + " getPartPos = null");
////            return null;
////        }
//        return new Vector(x / 16f, y / 16f, z / 16f);
//    }
//    EulerAngle getPartRot(int standId, String bodyPart, int frame) {
//        double x = getVar(standId, bodyPart, "x", frame);
//        double y = getVar(standId, bodyPart, "y", frame);
//        double z = getVar(standId, bodyPart, "z", frame);
////        if (x == null || y == null || z == null) {
////            //Bukkit.getLogger().info(bodyPart + " getPartRot = null");
////            return null;
////        }
//        return new EulerAngle(Math.toRadians(x), Math.toRadians(y), Math.toRadians(z));
//    }

//    double getVar(int standId, String bodyPart, String var, int frame) {
//        ConfigurationSection section = fc.getConfigurationSection(String.format("dummies.%d.%s.keyframes", standId, bodyPart, frame));
//        if (section == null) return 0;
//        Set<String> keyframes_fc = section.getKeys(false);
//        List<Integer> keyframes = new ArrayList<>();
//        keyframes_fc.forEach(keyframe -> {
//            if (fc.get(String.format("dummies.%d.%s.keyframes.%s.%s", standId, bodyPart, keyframe, var)) != null) {
//                keyframes.add(Integer.valueOf(keyframe));
//            }
//        });
//        Collections.sort(keyframes);
//        //Bukkit.getLogger().info(keyframes.toString());
//
//        if (keyframes.contains(frame)) {
//            return rawGetVar(standId, bodyPart, var, frame);
//        }
//        if (keyframes.size() >= 1 && frame > keyframes.get(keyframes.size()-1)) {
//            return rawGetVar(standId, bodyPart, var, keyframes.get(keyframes.size()-1));
//        }
//        for (int i = 0; i < keyframes.size(); i++) {
//            if (keyframes.get(i) > frame) {
//                return rawGetVar(standId, bodyPart, var, frame, keyframes.get(i-1), keyframes.get(i));
//            }
//        }
//        Bukkit.getLogger().info("getVar null");
//        return 0.0;
//    }

//    double rawGetVar(int standId, String bodyPart, String var, int frame) {
//        //Bukkit.getLogger().info(fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.%s", standId, bodyPart, frame, var)) + "");
//        return fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.%s", standId, bodyPart, frame, var));
//    }
//    double rawGetVar(int standId, String bodyPart, String var, int frame, int prev, int next) {
//        double varPrev = rawGetVar(standId, bodyPart, var, prev);
//        double varNext = rawGetVar(standId, bodyPart, var, next);
//        double value = ((double) frame-prev) / ((double) next-prev);
//        return varPrev + (varNext - varPrev) * value;
//    }

//    EulerAngle toAngle(Vector vector) {
//        return new EulerAngle(vector.getX(), vector.getY(), vector.getZ());
//    }

//    Vector getPartPos(int standId, String bodyPart, int frame) {
//        Vector vector = getPartPose(standId, bodyPart, frame);
//        if (vector == null) return null;
//        return new Vector(vector.getX()/16f, vector.getY()/16f, vector.getZ()/16f);
//    }
//    EulerAngle getPartRot(int standId, String bodyPart, int frame) {
//        Vector vector = getPartPose(standId, bodyPart, frame);
//        if (vector == null) Bukkit.getLogger().info(bodyPart + " " + frame + " null");
//        if (vector == null) return null;
//        EulerAngle angle = new EulerAngle(Math.toRadians(vector.getX()), Math.toRadians(vector.getY()), Math.toRadians(vector.getZ()));
//        return MathShit.convertZYXtoXZY(angle);
//    }

//    Vector getPartPos(int standId, String bodyPart, int frame) {
//        ConfigurationSection section = fc.getConfigurationSection(String.format("dummies.%d.%s.keyframes", standId, bodyPart));
//        if (section == null) return null;
//        Set<String> keyframes_fc = section.getKeys(false);
//        List<Integer> keyframes = new ArrayList<>();
//        keyframes_fc.forEach(keyframe -> keyframes.add(Integer.valueOf(keyframe)));
//        Collections.sort(keyframes);
//        if (keyframes.contains(frame))
//            return rawGetPartPos(standId, bodyPart, frame);
//        if (keyframes.size() >= 1 && frame > keyframes.get(keyframes.size()-1))
//            return rawGetPartPos(standId, bodyPart, keyframes.get(keyframes.size()-1));
//        for (int i = 0; i < keyframes.size(); i++) {
//            if (keyframes.get(i) > frame)
//                return rawGetPartPos(standId, bodyPart, frame, keyframes.get(i), keyframes.get(i-1));
//        }
//        return null;
//    }
//
//    EulerAngle getPartRot(int standId, String bodyPart, int frame) {
//        ConfigurationSection section = fc.getConfigurationSection(String.format("dummies.%d.%s.keyframes", standId, bodyPart));
//        if (section == null) return null;
//        Set<String> keyframes_fc = section.getKeys(false);
//        List<Integer> keyframes = new ArrayList<>();
//        keyframes_fc.forEach(keyframe -> keyframes.add(Integer.valueOf(keyframe)));
//        Collections.sort(keyframes);
//        if (keyframes.contains(frame))
//            return rawGetPartRot(standId, bodyPart, frame);
//        if (keyframes.size() >= 1 && frame > keyframes.get(keyframes.size()-1))
//            return rawGetPartRot(standId, bodyPart, keyframes.get(keyframes.size()-1));
//        for (int i = 0; i < keyframes.size(); i++) {
//            if (keyframes.get(i) > frame)
//                return rawGetPartRot(standId, bodyPart, frame, keyframes.get(i), keyframes.get(i-1));
//        }
//        return null;
//    }

    Keyframe getKeyframe(int standId, String bodyPart, int frame) {
        ConfigurationSection section = fc.getConfigurationSection(String.format("dummies.%d.%s.keyframes", standId, bodyPart));
        if (section == null) return null;
        Set<String> keyframes_fc = section.getKeys(false);
        List<Integer> keyframes = new ArrayList<>();
        keyframes_fc.forEach(keyframe -> keyframes.add(Integer.valueOf(keyframe)));
        Collections.sort(keyframes);
        if (keyframes.contains(frame))
            return rawGetKeyframe(standId, bodyPart, frame);
        if (keyframes.size() >= 1 && frame > keyframes.get(keyframes.size()-1))
            return rawGetKeyframe(standId, bodyPart, keyframes.get(keyframes.size()-1));
        for (int i = 0; i < keyframes.size(); i++) {
            if (keyframes.get(i) > frame)
                return rawGetKeyframe(standId, bodyPart, frame, keyframes.get(i), keyframes.get(i-1));
        }
        return null;
    }

//    EulerAngle rawGetPartRot(int standId, String bodyPart, int frame) {
//        double x = fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.x", standId, bodyPart, frame));
//        double y = fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.y", standId, bodyPart, frame));
//        double z = fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.z", standId, bodyPart, frame));
//        EulerAngle angle = new EulerAngle(Math.toRadians(x), -Math.toRadians(y), Math.toRadians(z));
//        //return angle;
//        return MathShit.convertZXYtoXZY(angle);
//    }
//
//    EulerAngle rawGetPartRot(int standId, String bodyPart, int frame, int prev, int next) {
//        EulerAngle posePrev = rawGetPartRot(standId, bodyPart, prev);
//        EulerAngle poseNext = rawGetPartRot(standId, bodyPart, next);
//        double value = ((double) frame-prev) / ((double) next-prev);
//        EulerAngle angle = MathShit.average(posePrev, poseNext, value);
//        //return MathShit.convertZXYtoXZY(angle);
//        return angle;
//    }

//    Vector rawGetPartPos(int standId, String bodyPart, int frame) {
//        double x = fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.x", standId, bodyPart, frame));
//        double y = fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.y", standId, bodyPart, frame));
//        double z = fc.getDouble(String.format("dummies.%d.%s.keyframes.%d.z", standId, bodyPart, frame));
//        return new Vector(x/16f, y/16f, z/16f);
//    }
//
//    Vector rawGetPartPos(int standId, String bodyPart, int frame, int prev, int next) {
//        Vector posePrev = rawGetPartPos(standId, bodyPart, prev);
//        Vector poseNext = rawGetPartPos(standId, bodyPart, next);
//        double value = ((double) frame-prev) / ((double) next-prev);
//        return MathShit.average(posePrev, poseNext, value);
//    }


    Keyframe rawGetKeyframe(int standId, String bodyPart, int frame) {
        String path = String.format("dummies.%d.%s.keyframes.%d.", standId, bodyPart, frame);
        double posX = fc.getDouble(path + "posX");
        double posY = fc.getDouble(path + "posY");
        double posZ = fc.getDouble(path + "posZ");
        Vector pos = new Vector(posX / 16f, posY / 16f, posZ / 16f);
        double rotX = fc.getDouble(path + "rotX");
        double rotY = fc.getDouble(path + "rotY");
        double rotZ = fc.getDouble(path + "rotZ");
        EulerAngle rot = MathShit.convertZXYtoXZY(new EulerAngle(Math.toRadians(rotX), -Math.toRadians(rotY), Math.toRadians(rotZ)));
        double bend = 0;
        if (fc.get(path + "bend") != null) bend = Math.toRadians(fc.getDouble(path + "bend"));
        String transition = "linear";
        if (fc.get(path + "transition") != null) transition = fc.getString(path + "transition");
        return new Keyframe(pos, rot, bend, transition);
    }

    Keyframe rawGetKeyframe(int standId, String bodyPart, int frame, int prev, int next) {
        Keyframe keyframePrev = rawGetKeyframe(standId, bodyPart, prev);
        Keyframe keyframeNext = rawGetKeyframe(standId, bodyPart, next);
        double rawValue = ((double) frame-prev) / ((double) next-prev);
        double value = Ease.ease(keyframePrev.getTransition(), rawValue);
        Vector pos = MathShit.average(keyframePrev.getPos(), keyframeNext.getPos(), value);
        EulerAngle rot = MathShit.average(keyframePrev.getRot(), keyframeNext.getRot(), value);
        double bend = MathShit.average(keyframePrev.getBend(), keyframeNext.getBend(), value);
        return new Keyframe(pos, rot, bend, keyframePrev.getTransition());
    }
}
