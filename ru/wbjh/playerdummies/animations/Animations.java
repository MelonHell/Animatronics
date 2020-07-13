package ru.wbjh.playerdummies.animations;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.util.EulerAngle;
import ru.wbjh.playerdummies.Main;
import ru.wbjh.playerdummies.callbacks.AnimationCallback;
import ru.wbjh.playerdummies.funcs.PolarRotate;
import ru.wbjh.playerdummies.objects.dummy.Dummy;

public class Animations {
  Executor requestExecutor = Executors.newSingleThreadExecutor();
  
  static Main plugin = (Main)Main.getPlugin(Main.class);
  
  public void runAnimation(FileConfiguration fileConfiguration, int id, Dummy dummy, double rot, int repeats, AnimationCallback callback) {
    this.requestExecutor.execute(() -> {
          try {
            Location location = dummy.location;
            List<Integer> poseIdsList = fileConfiguration.getList("animations." + id + ".poses");
            List<Integer> delaysList = fileConfiguration.getList("animations." + id + ".delays");
            Bukkit.getLogger().info(fileConfiguration.getInt("poses.0.position.y") + "");
            int posesCount = poseIdsList.size();
            Pose[] pose = new Pose[posesCount + 1];
            for (int i = 0; i < posesCount; i++)
              pose[i] = new Pose(fileConfiguration, ((Integer)poseIdsList.get(i)).intValue()); 
            pose[posesCount] = new Pose(fileConfiguration, ((Integer)poseIdsList.get(0)).intValue());
            Thread.sleep(1000L);
            int fps = 18;
            for (int j = 0; j < repeats; j++) {
              for (int k = 0; k < posesCount; k++) {
                int delay = ((Integer)delaysList.get(k)).intValue();
                int frames = (int)Math.round((fps * delay) / 1000.0D);
                for (int m = 0; m < frames; m++) {
                  for (Player p : plugin.getServer().getOnlinePlayers()) {
                    if ((((k == 0) ? 1 : 0) & ((m == 2) ? 1 : 0)) != 0)
                      p.playSound(location, Sound.ENTITY_SLIME_HURT_SMALL, 0.2F, 0.8F); 
                    if ((((k == 1) ? 1 : 0) & ((m == 2) ? 1 : 0)) != 0)
                      p.playSound(location, Sound.ENTITY_SALMON_HURT, 0.2F, 0.8F); 
                  } 
                  boolean teleport = (m % 3 == 1);
                  loadPose(new Pose(pose[k], pose[k + 1], Double.valueOf(m / frames)), dummy, location, rot, teleport);
                  Thread.sleep((delay / frames));
                } 
              } 
            } 
            callback.done(dummy);
          } catch (InterruptedException e) {
            e.printStackTrace();
          } 
        });
  }
  
  public static void loadPose(Pose pose, Dummy dummy, Location loc, double rot, boolean teleport) {
    EulerAngle dummyRotation = pose.dummy.add(0.0D, rot, 0.0D);
    double[] result_rotate = PolarRotate.polar_rotate_2d(pose.pos_x, pose.pos_z, rot);
    dummy.location = (new Location(dummy.location.getWorld(), result_rotate[0], pose.pos_y, result_rotate[1])).add(loc);
    dummy.eulerAngle = dummyRotation;
    dummy.setHeadPose(pose.head, teleport);
    dummy.setBodyPose(pose.body, teleport);
    dummy.setLeftLegPose(pose.leftLeg, teleport);
    dummy.setRightLegPose(pose.rightLeg, teleport);
    dummy.setLeftArmPose(pose.leftArm, teleport);
    dummy.setRightArmPose(pose.rightArm, teleport);
    dummy.setDickPose(pose.dick, teleport);
  }
}
