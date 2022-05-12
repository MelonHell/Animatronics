package ru.melonhell.animatronics.animation.reader;

import com.google.gson.Gson;
import org.bukkit.util.EulerAngle;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics.animation.reader.useful_shit.Ease;
import ru.melonhell.animatronics.animation.reader.useful_shit.Keyframe;
import ru.melonhell.animatronics.animation.reader.useful_shit.miproject.MiProject;
import ru.melonhell.animatronics.animation.reader.useful_shit.miproject.timeline.Timeline;
import ru.melonhell.animatronics.animation.reader.useful_shit.miproject.timeline.TimelineKeyframe;
import ru.melonhell.animatronics.models.pose.PlayerModelPose;
import ru.melonhell.animatronics.utils.MathShit;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class MineImatorAnimationReader implements IAnimationReader {

    private final List<String> charIds = new ArrayList<>();
    private final MiProject miProject;

    public MineImatorAnimationReader(String path) throws IOException {
        Gson gson = new Gson();
        Reader reader = Files.newBufferedReader(Paths.get(path));
        miProject = gson.fromJson(reader, MiProject.class);
        for (Timeline timeline : miProject.getTimelines()) {
            if (Objects.equals(timeline.getType(), "char")) {
                charIds.add(timeline.getId());
            }
        }
    }

    @Override
    public PlayerModelPose getPose(int frame, int id) {
        String charId = charIds.get(id);
        List<Timeline> timelines = miProject.getTimelines();
        PlayerModelPose pose = new PlayerModelPose();
        for (Timeline timeline : timelines) {
            Keyframe keyframe = getKeyframe(frame, timeline.getKeyframes());
//			if (keyframe == null) continue;
            if (Objects.equals(timeline.getId(), charId)) {
                pose.setCharPos(keyframe.getPos());
                pose.setCharRot(keyframe.getRot());
            }
            if (Objects.equals(timeline.getType(), "bodypart") && Objects.equals(timeline.getPartOf(), charId)) {
                String modelPartName = timeline.getModelPartName();
//				if (modelPartName == null) continue;
                switch (modelPartName) {
                    case "head":
                        pose.setHeadPos(keyframe.getPos());
                        pose.setHeadRot(keyframe.getRot());
                        break;
                    case "body":
                        pose.setBodyPos(keyframe.getPos());
                        pose.setBodyRot(keyframe.getRot());
                        pose.setBodyBend(keyframe.getBend());
                        break;
                    case "left_leg":
                        pose.setLLegPos(keyframe.getPos());
                        pose.setLLegRot(keyframe.getRot());
                        pose.setLLegBend(keyframe.getBend());
                        break;
                    case "right_leg":
                        pose.setRLegPos(keyframe.getPos());
                        pose.setRLegRot(keyframe.getRot());
                        pose.setRLegBend(keyframe.getBend());
                        break;
                    case "left_arm":
                        pose.setLArmPos(keyframe.getPos());
                        pose.setLArmRot(keyframe.getRot());
                        pose.setLArmBend(keyframe.getBend());
                        break;
                    case "right_arm":
                        pose.setRArmPos(keyframe.getPos());
                        pose.setRArmRot(keyframe.getRot());
                        pose.setRArmBend(keyframe.getBend());
                        break;
                }
            }
        }
        return pose;
    }

    Keyframe getKeyframe(double frame, Map<String, TimelineKeyframe> timelineKeyframes) {
        List<Integer> keys = timelineKeyframes.keySet().stream().map(Integer::parseInt).collect(Collectors.toList());
        if (keys.size() == 0) return null;
        Collections.sort(keys);
        Keyframe keyframe = null;
        if (frame == 0 || keys.size() == 1) // Если кадр первый или единственный
            keyframe = rawGetKeyframe(timelineKeyframes, keys.get(0));
        if (frame > keys.get(keys.size() - 1)) // Если кадр после последнего
            keyframe = rawGetKeyframe(timelineKeyframes, keys.get(keys.size() - 1));
        for (int i = 0; i < keys.size(); i++) { // Остальные кадры
            if (keys.get(i) > frame) {
                keyframe = rawGetKeyframe(timelineKeyframes, frame, keys.get(i), keys.get(i - 1));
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

    Keyframe rawGetKeyframe(Map<String, TimelineKeyframe> timelineKeyframes, int frame) {
        TimelineKeyframe timelineKeyframe = timelineKeyframes.get(String.valueOf(frame));
        double posX = timelineKeyframe.getPosX();
        double posY = timelineKeyframe.getPosZ();
        double posZ = timelineKeyframe.getPosY();
        org.bukkit.util.Vector pos = new Vector(posX / 16f, posY / 16f, posZ / 16f);
        double rotX = timelineKeyframe.getRotX();
        double rotY = timelineKeyframe.getRotZ();
        double rotZ = timelineKeyframe.getRotY();
        EulerAngle rot = new EulerAngle(Math.toRadians(rotX), -Math.toRadians(rotY), Math.toRadians(rotZ));
        double bend = Math.toRadians(timelineKeyframe.getBendAngleX());
        String transitionName = timelineKeyframe.getTransition();
        if (transitionName == null) transitionName = "linear";
        return new Keyframe(pos, rot, bend, Ease.get(transitionName));
    }

    Keyframe rawGetKeyframe(Map<String, TimelineKeyframe> timelineKeyframes, double frame, int prev, int next) {
        Keyframe keyframePrev = rawGetKeyframe(timelineKeyframes, prev);
        Keyframe keyframeNext = rawGetKeyframe(timelineKeyframes, next);
        double rawValue = (frame - prev) / (next - prev);
        double value = keyframePrev.getTransition().interpolate(rawValue);
        Vector pos = MathShit.average(keyframePrev.getPos(), keyframeNext.getPos(), value);
        EulerAngle rot = MathShit.average(keyframePrev.getRot(), keyframeNext.getRot(), value);
        double bend = MathShit.average(keyframePrev.getBend(), keyframeNext.getBend(), value);
        return new Keyframe(pos, rot, bend, keyframePrev.getTransition());
    }

    @Override
    public int getAnimationCount() {
        return charIds.size();
    }
}
