package ru.melonhell.animatronics2.legacy.animation.reader;

import com.google.gson.Gson;
import lombok.Getter;
import org.apache.commons.geometry.euclidean.threed.rotation.QuaternionRotation;
import org.bukkit.util.Vector;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.Ease;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.Keyframe;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.RawKeyframe;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.MiProject;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline.Timeline;
import ru.melonhell.animatronics2.legacy.animation.reader.useful_shit.miproject.timeline.TimelineKeyframe;
import ru.melonhell.animatronics2.legacy.math.MathShit;
import ru.melonhell.animatronics2.legacy.models.pose.PlayerModelPose;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class MineImatorAnimReader implements IAnimReader {

    private final String charId;
    private final MiProject miProject;
    @Getter
    private final int frames;
    @Getter
    private final boolean cycle;
    @Getter
    private final int tempo;

    public MineImatorAnimReader(String path, String charId, int frames, boolean cycle) throws IOException {
        this.frames = frames;
        this.cycle = cycle;
        this.charId = charId;
        Reader reader = Files.newBufferedReader(Paths.get(path));
        this.miProject = new Gson().fromJson(reader, MiProject.class);
        this.tempo = miProject.getProject().getTempo();
    }

    @Override
    public PlayerModelPose getPose(int frame) {
        List<Timeline> timelines = miProject.getTimelines();
        PlayerModelPose pose = new PlayerModelPose();
        double i = frame * miProject.getProject().getTempo() / 20.0;
        for (Timeline timeline : timelines) {
            Keyframe keyframe = getKeyframe(i, timeline.getKeyframes());
			if (keyframe == null) continue;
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
        RawKeyframe keyframe = null;
        if (frame == 0 || keys.size() == 1) // Если кадр первый или единственный
            keyframe = getRawKeyframe(timelineKeyframes, keys.get(0));
        else if (frame >= keys.get(keys.size() - 1)) // Если кадр после последнего
            keyframe = getRawKeyframe(timelineKeyframes, keys.get(keys.size() - 1));
        else
            for (int i = 1; i < keys.size(); i++) { // Остальные кадры
                if (keys.get(i) == frame) {
                    keyframe = getRawKeyframe(timelineKeyframes, keys.get(i));
                    break;
                } else if (keys.get(i) > frame) {
                    keyframe = getRawKeyframe(timelineKeyframes, frame, keys.get(i), keys.get(i - 1));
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

    RawKeyframe getRawKeyframe(Map<String, TimelineKeyframe> timelineKeyframes, int frame) {
        TimelineKeyframe timelineKeyframe = timelineKeyframes.get(String.valueOf(frame));
        double posX = timelineKeyframe.getPosX();
        double posY = timelineKeyframe.getPosZ();
        double posZ = timelineKeyframe.getPosY();
        org.bukkit.util.Vector pos = new Vector(posX / 16f, posY / 16f, posZ / 16f);
        double rotX = timelineKeyframe.getRotX();
        double rotY = timelineKeyframe.getRotZ();
        double rotZ = timelineKeyframe.getRotY();
        Vector rot = new Vector(Math.toRadians(rotX), -Math.toRadians(rotY), Math.toRadians(rotZ));
        double bend = Math.toRadians(timelineKeyframe.getBendAngleX());
        String transitionName = timelineKeyframe.getTransition();
        if (transitionName == null) transitionName = "linear";
        return new RawKeyframe(pos, rot, bend, Ease.get(transitionName));
    }

    RawKeyframe getRawKeyframe(Map<String, TimelineKeyframe> timelineKeyframes, double frame, int prev, int next) {
        RawKeyframe keyframePrev = getRawKeyframe(timelineKeyframes, prev);
        RawKeyframe keyframeNext = getRawKeyframe(timelineKeyframes, next);
        double rawValue = (frame - prev) / (next - prev);
        double value = keyframePrev.getTransition().interpolate(rawValue);
        Vector pos = MathShit.average(keyframePrev.getPos(), keyframeNext.getPos(), value);
        Vector rot = MathShit.average(keyframePrev.getRot(), keyframeNext.getRot(), value);
        double bend = MathShit.average(keyframePrev.getBend(), keyframeNext.getBend(), value);
        return new RawKeyframe(pos, rot, bend, keyframePrev.getTransition());
    }
}
