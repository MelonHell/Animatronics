package ru.melonhell.animatronics.animation.reader;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.animation.reader.useful_shit.Ease;
import ru.melonhell.animatronics.animation.reader.useful_shit.Keyframe;
import ru.melonhell.animatronics.models.pose.PlayerModelPose;
import ru.melonhell.animatronics.utils.MathShit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@RequiredArgsConstructor
public class PlayerDummiesAnimationReader implements IAnimationReader {

    private final List<FileConfiguration> fcList;

    @Override
    public PlayerModelPose getPose(int frame, int id) {
        if (id >= fcList.size()) throw new RuntimeException("Сука ебланище, лист аут оф индекс или как оно там");
        FileConfiguration fc = fcList.get(id);
        double tempo = (fc.get("tempo") != null) ? fc.getDouble("tempo") : 20.0;
        double i = frame * tempo / 20.0;
        PlayerModelPose pose = new PlayerModelPose();
        Keyframe keyframe;
        keyframe = getKeyframe("char", i, id);
        if (keyframe != null) {
            pose.setCharPos(keyframe.getPos());
            pose.setCharRot(keyframe.getRot());
        }
        keyframe = getKeyframe("head", i, id);
        if (keyframe != null) {
            pose.setHeadPos(keyframe.getPos());
            pose.setHeadRot(keyframe.getRot());
        }
        keyframe = getKeyframe("body", i, id);
        if (keyframe != null) {
            pose.setBodyPos(keyframe.getPos());
            pose.setBodyRot(keyframe.getRot());
            pose.setBodyBend(keyframe.getBend());
        }
        keyframe = getKeyframe("lLeg", i, id);
        if (keyframe != null) {
            pose.setLLegPos(keyframe.getPos());
            pose.setLLegRot(keyframe.getRot());
            pose.setLLegBend(keyframe.getBend());
        }
        keyframe = getKeyframe("rLeg", i, id);
        if (keyframe != null) {
            pose.setRLegPos(keyframe.getPos());
            pose.setRLegRot(keyframe.getRot());
            pose.setRLegBend(keyframe.getBend());
        }
        keyframe = getKeyframe("lArm", i, id);
        if (keyframe != null) {
            pose.setLArmPos(keyframe.getPos());
            pose.setLArmRot(keyframe.getRot());
            pose.setLArmBend(keyframe.getBend());
        }
        keyframe = getKeyframe("rArm", i, id);
        if (keyframe != null) {
            pose.setRArmPos(keyframe.getPos());
            pose.setRArmRot(keyframe.getRot());
            pose.setRArmBend(keyframe.getBend());
        }
        keyframe = getKeyframe("dick", i, id);
        if (keyframe != null)
            pose.setDickRot(keyframe.getRot());
        return pose;
    }

    @Override
    public int getAnimationCount() {
        return fcList.size();
    }

    Keyframe getKeyframe(String bodyPart, double frame, int id) {
        if (id >= fcList.size()) throw new RuntimeException("Сука ебланище, лист аут оф индекс или как оно там");
        FileConfiguration fc = fcList.get(id);
        ConfigurationSection section = fc.getConfigurationSection(String.format("%s.keyframes", bodyPart));
        if (section == null) return null;
        Set<String> keyframes_fc = section.getKeys(false);
        List<Integer> keyframes = new ArrayList<>();
        keyframes_fc.forEach(keyframe -> keyframes.add(Integer.valueOf(keyframe)));
        if (keyframes.size() == 0) return null;
        Collections.sort(keyframes);
        Keyframe keyframe = null;
        if (frame == 0 || keyframes.size() == 1) // Если кадр первый или единственный
            keyframe = rawGetKeyframe(bodyPart, keyframes.get(0), id);
        if (frame > keyframes.get(keyframes.size() - 1)) // Если кадр после последнего
            keyframe = rawGetKeyframe(bodyPart, keyframes.get(keyframes.size() - 1), id);
        for (int i = 0; i < keyframes.size(); i++) { // Остальные кадры
            if (keyframes.get(i) > frame) {
                keyframe = rawGetKeyframe(bodyPart, frame, keyframes.get(i), keyframes.get(i - 1), id);
                break;
            }
        }
        if (keyframe == null) return null;
        return convertZXYtoXZY(keyframe);
    }

    Keyframe convertZXYtoXZY(Keyframe keyframe) {
        EulerAngle rot = MathShit.convertZXYtoXZY(keyframe.getRot());
        keyframe.setRot(rot);
        return keyframe;
    }

    Keyframe rawGetKeyframe(String bodyPart, int frame, int id) {
        if (id >= fcList.size()) throw new RuntimeException("Сука ебланище, лист аут оф индекс или как оно там");
        FileConfiguration fc = fcList.get(id);
        String path = String.format("%s.keyframes.%d.", bodyPart, frame);
        double posX = fc.getDouble(path + "posX");
        double posY = fc.getDouble(path + "posY");
        double posZ = fc.getDouble(path + "posZ");
        Vector pos = new Vector(posX / 16f, posY / 16f, posZ / 16f);
        double rotX = fc.getDouble(path + "rotX");
        double rotY = fc.getDouble(path + "rotY");
        double rotZ = fc.getDouble(path + "rotZ");
        EulerAngle rot = new EulerAngle(Math.toRadians(rotX), -Math.toRadians(rotY), Math.toRadians(rotZ));
        double bend = Math.toRadians(fc.getDouble(path + "bend", 0));
        String transitionName = fc.getString(path + "transition", "linear");
        return new Keyframe(pos, rot, bend, Ease.get(transitionName));
    }

    Keyframe rawGetKeyframe(String bodyPart, double frame, int prev, int next, int id) {
        Keyframe keyframePrev = rawGetKeyframe(bodyPart, prev, id);
        Keyframe keyframeNext = rawGetKeyframe(bodyPart, next, id);
        double rawValue = (frame - prev) / (next - prev);
        double value = keyframePrev.getTransition().interpolate(rawValue);
        Vector pos = MathShit.average(keyframePrev.getPos(), keyframeNext.getPos(), value);
        EulerAngle rot = MathShit.average(keyframePrev.getRot(), keyframeNext.getRot(), value);
        double bend = MathShit.average(keyframePrev.getBend(), keyframeNext.getBend(), value);
        return new Keyframe(pos, rot, bend, keyframePrev.getTransition());
    }
}
