package fr.kokokaz.roleGestion;


import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Commands implements CommandExecutor {

	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String msg, String[] args) {
		Player player = (Player) sender;
		@SuppressWarnings("unused")
		String arg1 = "";
		
		if(args.length > 0) {
			arg1 = args[0].toString();
		}
		
		if(cmd.getName().equalsIgnoreCase("RG-openGUI")){
			PluginListeners.openGUI(player);
			return true;
		}
		
		return false;
	}
}