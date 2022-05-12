package ru.wbjh.hotcoffee.sex;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import ru.wbjh.library.api.KeyBindsAPI;
import ru.wbjh.library.api.MetadataAPI;
import ru.wbjh.library.api.PlayerDataAPI;

import static ru.wbjh.hotcoffee.HotCoffee.messageSender;

public class SexRequest {

	interface GenderCallback {
		void select(String gender);
	}

	public static void send(Player player_from, Player player_to, String sex_pose) {
		callbackGender(player_from, (player_from_gender) -> {
			messageSender.sendTitle(player_to, 10, 200, 10, true, "titles.new_request", player_from.getName());
			MetadataAPI.set(player_to, "sex_from", player_from);
			player_from.playSound(player_from.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.25f, 1f);
			KeyBindsAPI.waitFOrShift(player_to, 11, (slot) -> {
				messageSender.stopTitle(player_to, 10);
				player_to.playSound(player_to.getLocation(), Sound.UI_BUTTON_CLICK, 0.25f, 1f);
				if (slot == 1) callbackGender(player_to, (player_to_gender) -> sexGender(player_from, player_from_gender, player_to, player_to_gender, sex_pose));
				else messageSender.sendTitle(player_from, 10, 50, 10, true, "titles.request_deny", player_to.getName());
			});
		});
	}

	public static void setGender(Player player) {
		setGender(player, (gender -> {}));
	}

	public static void setGender(Player player, GenderCallback callback) {
		messageSender.sendTitle(player, 10, 200, 10, true, "titles.gender");
		KeyBindsAPI.waitNumber(player, 2, 11, (slot) -> {
			String gender = "male";
			if (slot == 2) gender = "female";
			messageSender.stopTitle(player, 10);
			player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 0.25f, 1f);
			PlayerDataAPI.set(player, "hotCoffee.gender", gender);
			callback.select(gender);
		});
	}

	private static void callbackGender(Player player, GenderCallback callback) {
		String gender = PlayerDataAPI.getString(player, "hotCoffee.gender");
		if (gender == null) setGender(player, callback);
		else callback.select(gender);
	}

	public static void sexGender(Player playerFrom, String playerFromGender, Player playerTo, String playerToGender, String sexPose) {
		if (!playerFromGender.equalsIgnoreCase(playerToGender)) {
			boolean isPlayerFromMale = (playerFromGender.equalsIgnoreCase("male"));
			Sex.sex(playerFrom, playerTo, sexPose, isPlayerFromMale, !isPlayerFromMale, isPlayerFromMale);
			return;
		}
		boolean isMale = playerFromGender.equalsIgnoreCase("male");
		String title = "titles.gay";
		if (!isMale) title = "titles.lesbian";
		messageSender.sendTitle(playerFrom, 10, 200, 10, true, title);
		KeyBindsAPI.waitNumber(playerFrom, 2, 11, (slot) -> {
			messageSender.stopTitle(playerFrom, 10);
			playerFrom.playSound(playerFrom.getLocation(), Sound.UI_BUTTON_CLICK, 0.25f, 1f);
			Sex.sex(playerFrom, playerTo, sexPose, isMale, isMale, (slot == 1));
		});
	}
}