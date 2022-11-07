package ru.melonhell.animatronics2.legacy.requests;

import lombok.RequiredArgsConstructor;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.springframework.stereotype.Component;
import ru.melonhell.animatronics2.legacy.data.config.requests.Message;
import ru.melonhell.animatronics2.legacy.data.config.requests.RequestMessages;
import ru.melonhell.animatronics2.legacy.legacy.TwoPlayerAnimation;

import java.util.HashMap;

@Component
@RequiredArgsConstructor
public class AnimationRequestSender {

	private final KeyRequest keyRequest;
	private final TwoPlayerAnimation twoPlayerAnimation;

	public void send(Player playerFrom, Player playerTo, String animName, RequestMessages requestMessages) {
		sendMessage(playerTo, requestMessages.getNewRequest(), playerFrom.getName());
		playerTo.playSound(playerTo.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.25f, 1f);

		HashMap<Trigger, Runnable> actions = new HashMap<>();
		actions.put(Trigger.SWAP_HAND, () -> {
			stopTitle(playerTo);
			playerTo.playSound(playerTo.getLocation(), Sound.UI_BUTTON_CLICK, 0.25f, 1f);
			sendForce(playerFrom, playerTo, animName, requestMessages);
		});
		actions.put(Trigger.SNEAK, () -> {
			stopTitle(playerTo);
			playerTo.playSound(playerTo.getLocation(), Sound.UI_BUTTON_CLICK, 0.25f, 1f);
			sendMessage(playerFrom, requestMessages.getDeny(), playerTo.getName());
		});
		keyRequest.send(playerTo, actions, 220);
	}

	public void sendForce(Player playerFrom, Player playerTo, String animName, RequestMessages requestMessages) {
		sendMessage(playerFrom, requestMessages.getSelect(), playerFrom.getName());

		HashMap<Trigger, Runnable> actions = new HashMap<>();
		actions.put(Trigger.SLOT_1, () -> {
			stopTitle(playerFrom);
			playerFrom.playSound(playerFrom.getLocation(), Sound.UI_BUTTON_CLICK, 0.25f, 1f);
			twoPlayerAnimation.play(playerFrom, playerTo, playerFrom.getLocation(), animName);
		});
		actions.put(Trigger.SLOT_2, () -> {
			stopTitle(playerFrom);
			playerFrom.playSound(playerFrom.getLocation(), Sound.UI_BUTTON_CLICK, 0.25f, 1f);
			twoPlayerAnimation.play(playerTo, playerFrom, playerFrom.getLocation(), animName);
		});
		keyRequest.send(playerFrom, actions, 220);
	}

	private void sendMessage(Player player, Message message, String senderName) {
		player.sendTitle(ChatColor.translateAlternateColorCodes('&', message.getTitle().replace("%sender%", senderName)), ChatColor.translateAlternateColorCodes('&', message.getSubtitle().replace("%sender%", senderName)), 10, 200, 10);
		if (!message.getChat().isEmpty()) player.sendMessage(ChatColor.translateAlternateColorCodes('&', message.getChat().replace("%sender%", senderName)));
	}

	private void stopTitle(Player player) {
		player.sendTitle(null, null, 0, 0, 0);
	}
}