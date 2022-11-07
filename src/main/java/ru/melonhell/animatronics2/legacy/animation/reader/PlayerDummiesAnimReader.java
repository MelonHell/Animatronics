package ru.melonhell.animatronics2.legacy.animation.reader;

import lombok.Getter;
import lombok.Setter;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.Ease;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.Keyframe;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.RawKeyframe;
import ru.melonhell.animatronics2.legacy.math.MathShit;
import ru.melonhell.animatronics2.legacy.models.pose.PlayerModelPose;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Getter
@Setter
public class PlayerDummiesAnimReader implements IAnimReader {

    private final FileConfiguration fc;
    @Getter
    private final int frames;
    @Getter
    private final boolean cycle;
    @Getter
    private final int tempo;

    public PlayerDummiesAnimReader(FileConfiguration fc, int frames, boolean cycle) {
        this.fc = fc;
        this.frames = frames;
        this.cycle = cycle;
        this.tempo = fc.getInt("tempo");
    }


    @Override
    public PlayerModelPose getPose(int frame) {
        double tempo = (fc.get("tempo") != null) ? fc.getDouble("tempo") : 20.0;
        double i = frame * tempo / 20.0;
        PlayerModelPose pose = new PlayerModelPose();
        Keyframe keyframe;
        keyframe = getKeyframe("char", i);
        if (keyframe != null) {
            pose.setCharPos(keyframe.getPos());
            pose.setCharRot(keyframe.getRot());
        }
        keyframe = getKeyframe("head", i);
        if (keyframe != null) {
            pose.setHeadPos(keyframe.getPos());
            pose.setHeadRot(keyframe.getRot());
        }
        keyframe = getKeyframe("body", i);
        if (keyframe != null) {
            pose.setBodyPos(keyframe.getPos());
            pose.setBodyRot(keyframe.getRot());
            pose.setBodyBend(keyframe.getBend());
        }
        keyframe = getKeyframe("lLeg", i);
        if (keyframe != null) {
            pose.setLLegPos(keyframe.getPos());
            pose.setLLegRot(keyframe.getRot());
            pose.setLLegBend(keyframe.getBend());
        }
        keyframe = getKeyframe("rLeg", i);
        if (keyframe != null) {
            pose.setRLegPos(keyframe.getPos());
            pose.setRLegRot(keyframe.getRot());
            pose.setRLegBend(keyframe.getBend());
        }
        keyframe = getKeyframe("lArm", i);
        if (keyframe != null) {
            pose.setLArmPos(keyframe.getPos());
            pose.setLArmRot(keyframe.getRot());
            pose.setLArmBend(keyframe.getBend());
        }
        keyframe = getKeyframe("rArm", i);
        if (keyframe != null) {
            pose.setRArmPos(keyframe.getPos());
            pose.setRArmRot(keyframe.getRot());
            pose.setRArmBend(keyframe.getBend());
        }
        return pose;
    }

    Keyframe getKeyframe(String bodyPart, double frame) {
        ConfigurationSection section = fc.getConfigurationSection(String.format("%s.keyframes", bodyPart));
        if (section == null) return null;
        Set<String> keyframes_fc = section.getKeys(false);
        List<Integer> keyframes = new ArrayList<>();
        keyframes_fc.forEach(keyframe -> keyframes.add(Integer.valueOf(keyframe)));
        if (keyframes.size() == 0) return null;
        Collections.sort(keyframes);
        RawKeyframe keyframe = null;
        if (frame == 0 || keyframes.size() == 1) // Если кадр первый или единственный
            keyframe = getRawKeyframe(bodyPart, keyframes.get(0));
        if (frame > keyframes.get(keyframes.size() - 1)) // Если кадр после последнего
            keyframe = getRawKeyframe(bodyPart, keyframes.get(keyframes.size() - 1));
        for (int i = 0; i < keyframes.size(); i++) { // Остальные кадры
            if (keyframes.get(i) > frame) {
                keyframe = getRawKeyframe(bodyPart, frame, keyframes.get(i), keyframes.get(i - 1));
                break;
            }
        }
        if (keyframe == null) return null;
        return convertZXYtoRotation(keyframe);
    }

    Keyframe convertZXYtoRotation(RawKeyframe keyframe) {
        QuaternionRotation rot = MathShit.convertZXYtoRotation(keyframe.getRot());
        return new Keyframe(keyframe.getPos(), rot, keyframe.getBend(), keyframe.getTransition());
    }

    RawKeyframe getRawKeyframe(String bodyPart, int frame) {
        String path = String.format("%s.keyframes.%d.", bodyPart, frame);
        double posX = fc.getDouble(path + "posX");
        double posY = fc.getDouble(path + "posY");
        double posZ = fc.getDouble(path + "posZ");
        Vector pos = new Vector(posX / 16f, posY / 16f, posZ / 16f);
        double rotX = fc.getDouble(path + "rotX");
        double rotY = fc.getDouble(path + "rotY");
        double rotZ = fc.getDouble(path + "rotZ");
        Vector rot = new Vector(Math.toRadians(rotX), -Math.toRadians(rotY), Math.toRadians(rotZ));
        double bend = Math.toRadians(fc.getDouble(path + "bend", 0));
        String transitionName = fc.getString(path + "transition", "linear");
        return new RawKeyframe(pos, rot, bend, Ease.get(transitionName));
    }

    RawKeyframe getRawKeyframe(String bodyPart, double frame, int prev, int next) {
        RawKeyframe keyframePrev = getRawKeyframe(bodyPart, prev);
        RawKeyframe keyframeNext = getRawKeyframe(bodyPart, next);
        double rawValue = (frame - prev) / (next - prev);
        double value = keyframePrev.getTransition().interpolate(rawValue);
        Vector pos = MathShit.average(keyframePrev.getPos(), keyframeNext.getPos(), value);
        Vector rot = MathShit.average(keyframePrev.getRot(), keyframeNext.getRot(), value);
        double bend = MathShit.average(keyframePrev.getBend(), keyframeNext.getBend(), value);
        return new RawKeyframe(pos, rot, bend, keyframePrev.getTransition());
    }
}
