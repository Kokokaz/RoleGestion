package fr.kokokaz.roleGestion;

import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {
	private static Main instance;

	@Override
	public void onEnable() {
		instance = this;
		getCommand("RG-openGUI").setExecutor(new Commands());
		getServer().getPluginManager().registerEvents(new PluginListeners(this), this);
		
		Bukkit.dispatchCommand(
		        Bukkit.getConsoleSender(),
		        "gamerule sendCommandFeedback false"
		);
	}
	
	public static Main getInstance() {
		return instance;
	}
}
