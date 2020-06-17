package ru.wbjh.hotcoffee.sex;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import ru.wbjh.hotcoffee.callbacks.AnimationCallback;
import ru.wbjh.hotcoffee.configs.PlayerData;
import ru.wbjh.hotcoffee.events.CameraLock;
import ru.wbjh.hotcoffee.objects.dummy.Dummy;

public class Sex {
  public static void sex(Player player_male, Player player_female, String sex_pose) {
    Location sex_loc = player_male.getLocation();
    double sex_rot = Math.toRadians(sex_loc.getYaw());
    Location camera_loc = (new Location(sex_loc.getWorld(), 0.0D, 1.75D, 0.0D)).add(sex_loc);
    CameraLock.lockCamera(player_male, camera_loc);
    CameraLock.lockCamera(player_female, camera_loc);
    AnimationCallback callback_player_male = dummy -> {
        CameraLock.unlockCamera(player_male);
        dummy.remove();
      };
    AnimationCallback callback_player_female = dummy -> {
        CameraLock.unlockCamera(player_female);
        dummy.remove();
      };
    Dummy dummy_male = new Dummy(sex_loc, true);
    dummy_male.setSkin(PlayerData.getSkin(player_male));
    dummy_male.runAnimation(sex_pose, 0, sex_rot, 10, callback_player_male);
    Dummy dummy_female = new Dummy(sex_loc);
    dummy_female.setSkin(PlayerData.getSkin(player_female));
    dummy_female.runAnimation(sex_pose, 1, sex_rot, 10, callback_player_female);
  }
}
