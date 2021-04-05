package ru.wbjh.playerdummies.animations;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.wbjh.playerdummies.funcs.MathShit;
import ru.wbjh.playerdummies.funcs.Scheduler;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@RequiredArgsConstructor
public class AnimationLoader {

    final Dummy dummy;
    final FileConfiguration fc;
    final Location location;
    final double yaw;

    Runnable callback = () -> {};

    boolean isPlaying = false;

    public void play(int duration, int speed) {
        setPlaying(true);
        for (int i = 0; i < duration; i+=speed) {
            int finalI = i;
            Scheduler.delayed(() -> {
                if (isPlaying()) loadFrame(finalI);
            }, i * speed);
        }
        Scheduler.delayed(() -> {
            if (isPlaying()) {
                callback.run();
                setPlaying(false);
            }
        }, duration * speed);
    }

    public void stop() {
        setPlaying(false);
        callback.run();
    }

    public void playCycle(int duration, int frames, int speed) {
        setPlaying(true);
        for (int i = 0; i < duration; i+=speed) {
            int finalI = i % frames;
            Scheduler.delayed(() -> {
                if (isPlaying()) loadFrame(finalI);
            }, i * speed);
        }
        Scheduler.delayed(() -> {
            if (isPlaying()) {
                callback.run();
                setPlaying(false);
            }
        }, duration * speed);
    }

    public void loadFrame(int frame) {
        double tempo = (fc.get("tempo") != null) ? fc.getDouble("tempo") : 20.0;
        Pose pose = getPose(frame * tempo / 20.0);
        dummy.loadPose(pose, location, yaw);
    }

    Pose getPose(double frame) {
        Pose pose = new Pose();
        Keyframe keyframe;
        keyframe = getKeyframe("char", frame);
        if (keyframe != null) {
            pose.setCharPos(keyframe.getPos());
            pose.setCharRot(keyframe.getRot());
        }
        keyframe = getKeyframe("head", frame);
        if (keyframe != null) {
            pose.setHeadPos(keyframe.getPos());
            pose.setHeadRot(keyframe.getRot());
        }
        keyframe = getKeyframe("body", frame);
        if (keyframe != null) {
            pose.setBodyPos(keyframe.getPos());
            pose.setBodyRot(keyframe.getRot());
            pose.setBodyBend(keyframe.getBend());
        }
        keyframe = getKeyframe("lLeg", frame);
        if (keyframe != null) {
            pose.setLLegPos(keyframe.getPos());
            pose.setLLegRot(keyframe.getRot());
            pose.setLLegBend(keyframe.getBend());
        }
        keyframe = getKeyframe("rLeg", frame);
        if (keyframe != null) {
            pose.setRLegPos(keyframe.getPos());
            pose.setRLegRot(keyframe.getRot());
            pose.setRLegBend(keyframe.getBend());
        }
        keyframe = getKeyframe("lArm", frame);
        if (keyframe != null) {
            pose.setLArmPos(keyframe.getPos());
            pose.setLArmRot(keyframe.getRot());
            pose.setLArmBend(keyframe.getBend());
        }
        keyframe = getKeyframe("rArm", frame);
        if (keyframe != null) {
            pose.setRArmPos(keyframe.getPos());
            pose.setRArmRot(keyframe.getRot());
            pose.setRArmBend(keyframe.getBend());
        }
        keyframe = getKeyframe("dick", frame);
        if (keyframe != null)
            pose.setDickRot(keyframe.getRot());
        return pose;
    }

    Keyframe getKeyframe(String bodyPart, double frame) {
        ConfigurationSection section = fc.getConfigurationSection(String.format("%s.keyframes", bodyPart));
        if (section == null) return null;
        Set<String> keyframes_fc = section.getKeys(false);
        List<Integer> keyframes = new ArrayList<>();
        keyframes_fc.forEach(keyframe -> keyframes.add(Integer.valueOf(keyframe)));
        Collections.sort(keyframes);
//        if (keyframes.contains(frame))
//            return rawGetKeyframe(bodyPart, (int) Math.round(frame), true);
        if (keyframes.size() >= 1 && frame > keyframes.get(keyframes.size()-1))
            return rawGetKeyframe(bodyPart, keyframes.get(keyframes.size()-1), true);
        for (int i = 0; i < keyframes.size(); i++) {
            if (keyframes.get(i) > frame)
                return rawGetKeyframe(bodyPart, frame, keyframes.get(i), keyframes.get(i-1));
        }
        return null;
    }

    Keyframe rawGetKeyframe(String bodyPart, int frame, boolean convert) {
        String path = String.format("%s.keyframes.%d.", bodyPart, frame);
        double posX = fc.getDouble(path + "posX");
        double posY = fc.getDouble(path + "posY");
        double posZ = fc.getDouble(path + "posZ");
        Vector pos = new Vector(posX / 16f, posY / 16f, posZ / 16f);
        double rotX = fc.getDouble(path + "rotX");
        double rotY = fc.getDouble(path + "rotY");
        double rotZ = fc.getDouble(path + "rotZ");
        EulerAngle rot = new EulerAngle(Math.toRadians(rotX), -Math.toRadians(rotY), Math.toRadians(rotZ));
        if (convert) rot = MathShit.convertZXYtoXZY(rot);
        double bend = 0;
        if (fc.get(path + "bend") != null) bend = Math.toRadians(fc.getDouble(path + "bend"));
        String transition = "linear";
        if (fc.get(path + "transition") != null) transition = fc.getString(path + "transition");
        return new Keyframe(pos, rot, bend, transition);
    }

    Keyframe rawGetKeyframe(String bodyPart, double frame, int prev, int next) {
        Keyframe keyframePrev = rawGetKeyframe(bodyPart, prev, false);
        Keyframe keyframeNext = rawGetKeyframe(bodyPart, next, false);
        double rawValue = (frame-prev) / (next-prev);
        double value = Ease.ease(keyframePrev.getTransition(), rawValue);
        Vector pos = MathShit.average(keyframePrev.getPos(), keyframeNext.getPos(), value);
        EulerAngle rot = MathShit.average(keyframePrev.getRot(), keyframeNext.getRot(), value);
        rot = MathShit.convertZXYtoXZY(rot);
        double bend = MathShit.average(keyframePrev.getBend(), keyframeNext.getBend(), value);
        return new Keyframe(pos, rot, bend, keyframePrev.getTransition());
    }
}
