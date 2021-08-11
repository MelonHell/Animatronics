package ru.wbjh.playerdummies.funcs;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitScheduler;
import ru.wbjh.playerdummies.PlayerDummies;

@RequiredArgsConstructor
public class Scheduler {
	private final BukkitScheduler scheduler = Bukkit.getScheduler();
	private final PlayerDummies plugin;

	public int delayed(Runnable runnable, int delay) {
		return scheduler.scheduleSyncDelayedTask(plugin, runnable, delay);
	}

	public int repeating(Runnable runnable, int i, int j) {
		return scheduler.scheduleSyncRepeatingTask(plugin, runnable, i, j);
	}

	public void stop(int id) {
		scheduler.cancelTask(id);
	}
}
