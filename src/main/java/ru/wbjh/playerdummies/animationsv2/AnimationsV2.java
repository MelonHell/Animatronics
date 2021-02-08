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
            }, i * speed);
        }
    }

    public void testRun(int frames, int speed, Runnable runnable) {
        for (int i = 0; i < frames; i+=speed) {
            int finalI = i;
            Scheduler.delayed(() -> {
                loadFrame(finalI);
                Bukkit.getLogger().info("frame: " + finalI);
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
        return pose;
    }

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
