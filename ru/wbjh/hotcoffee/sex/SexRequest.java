package ru.wbjh.hotcoffee.sex;

import com.connorlinfoot.titleapi.TitleAPI;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.metadata.Metadatable;
import ru.wbjh.hotcoffee.callbacks.GenderCallback;
import ru.wbjh.hotcoffee.callbacks.NumberCallback;
import ru.wbjh.hotcoffee.configs.MessagesConfig;
import ru.wbjh.hotcoffee.configs.PlayerData;
import ru.wbjh.hotcoffee.events.KeyBinds;
import ru.wbjh.hotcoffee.funcs.MetadataManager;

public class SexRequest {
  public static void send(final Player player_from, final Player player_to, final String sex_pose) {
    GenderCallback genderCallback1 = new GenderCallback() {
        public void select(Player p, final String player_from_gender) {
          TitleAPI.sendTitle(player_to, Integer.valueOf(10), Integer.valueOf(200), Integer.valueOf(10), MessagesConfig.get("sex_request.send_title", player_from.getName()), MessagesConfig.get("sex_request.send_subtitle"));
          MetadataManager.set((Metadatable)player_to, "sex_from", player_from);
          NumberCallback callback = new NumberCallback() {
              public void select(Player p, int slot) {
                TitleAPI.sendTitle(player_to, Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(10), MessagesConfig.get("sex_request.send_title", player_from.getName()), MessagesConfig.get("sex_request.send_subtitle"));
                if (slot == 1) {
                  GenderCallback genderCallback2 = new GenderCallback() {
                      public void select(Player p, String player_to_gender) {
                        SexRequest.sexGender(player_from, player_from_gender, player_to, player_to_gender, sex_pose);
                      }
                    };
                  SexRequest.callbackGender(player_to, genderCallback2);
                } else if (slot == 2) {
                  TitleAPI.sendTitle(player_from, Integer.valueOf(10), Integer.valueOf(50), Integer.valueOf(10), MessagesConfig.get("sex_request.deny_title"), MessagesConfig.get("sex_request.deny_subtitle", player_to.getName()));
                } 
              }
            };
          KeyBinds.waitNumber(player_to, 2, callback);
        }
      };
    callbackGender(player_from, genderCallback1);
  }
  
  public static void setGender(final Player player, final GenderCallback callback) {
    TitleAPI.sendTitle(player, Integer.valueOf(10), Integer.valueOf(200), Integer.valueOf(10), MessagesConfig.get("gender.title"), MessagesConfig.get("gender.subtitle"));
    NumberCallback numberCallback = new NumberCallback() {
        public void select(Player p, int slot) {
          String gender = null;
          FileConfiguration playerData = PlayerData.get(player);
          TitleAPI.sendTitle(player, Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(10), MessagesConfig.get("gender.title"), MessagesConfig.get("gender.subtitle"));
          if (slot == 1) {
            gender = "male";
          } else if (slot == 2) {
            gender = "female";
          } 
          playerData.set("gender", gender);
          PlayerData.save(player, playerData);
          callback.select(player, gender);
        }
      };
    KeyBinds.waitNumber(player, 2, numberCallback);
  }
  
  private static String getGender(Player player) {
    FileConfiguration playerData = PlayerData.get(player);
    return playerData.getString("gender");
  }
  
  private static void callbackGender(Player player, GenderCallback callback) {
    String gender = getGender(player);
    if (gender == null) {
      setGender(player, callback);
    } else {
      callback.select(player, gender);
    } 
  }
  
  private static void sexGender(final Player player_from, String player_from_gender, final Player player_to, String player_to_gender, final String sex_pose) {
    if (!player_from_gender.equals(player_to_gender)) {
      if (player_from_gender.equals("male")) {
        Sex.sex(player_from, player_to, sex_pose);
      } else {
        Sex.sex(player_to, player_from, sex_pose);
      } 
    } else {
      NumberCallback numberCallback;
      if (player_from_gender.equals("male")) {
        TitleAPI.sendTitle(player_from, Integer.valueOf(10), Integer.valueOf(200), Integer.valueOf(10), MessagesConfig.get("samesex.gay.title"), MessagesConfig.get("samesex.gay.subtitle"));
        numberCallback = new NumberCallback() {
            public void select(Player p, int slot) {
              TitleAPI.sendTitle(player_from, Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(10), MessagesConfig.get("samesex.gay.title"), MessagesConfig.get("samesex.gay.subtitle"));
              if (slot == 1) {
                Sex.sex(player_from, player_to, sex_pose);
              } else if (slot == 2) {
                Sex.sex(player_to, player_from, sex_pose);
              } 
            }
          };
      } else {
        TitleAPI.sendTitle(player_from, Integer.valueOf(10), Integer.valueOf(200), Integer.valueOf(10), MessagesConfig.get("samesex.lesbian.title"), MessagesConfig.get("samesex.lesbian.subtitle"));
        numberCallback = new NumberCallback() {
            public void select(Player p, int slot) {
              TitleAPI.sendTitle(player_from, Integer.valueOf(0), Integer.valueOf(0), Integer.valueOf(10), MessagesConfig.get("samesex.lesbian.title"), MessagesConfig.get("samesex.lesbian.subtitle"));
              if (slot == 1) {
                Sex.sex(player_from, player_to, sex_pose);
              } else if (slot == 2) {
                Sex.sex(player_to, player_from, sex_pose);
              } 
            }
          };
      } 
      KeyBinds.waitNumber(player_from, 2, numberCallback);
    } 
  }
}
