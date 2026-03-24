package fr.kokokaz.roleGestion.gui;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import fr.kokokaz.roleGestion.InteractionGUI.open;
import fr.kokokaz.roleGestion.data.BddSync;
import net.wesjd.anvilgui.AnvilGUI;

public class NameConfigurationGUI {
	static BddSync BDD;
	
	NameConfigurationGUI(BddSync Bdd) {
		BDD = Bdd;
	}
	
	@SuppressWarnings("deprecation")
	public static void openAnvilForRoleName(RuleConfigurationGUI gui, Player player, Plugin plugin) {	
		new AnvilGUI.Builder()
	    .plugin(plugin)
	    .title("Renommer la règle")
	    .text("Nouveau nom")
	    .onClickAsync((slot, stateSnapshot) -> {
	        String text = stateSnapshot.getText();
	        
	        if(text.length() > 16) return java.util.concurrent.CompletableFuture.completedFuture(AnvilGUI.Response.text("Nom trop long !"));        
	        if(!gui.changeName(text)) return java.util.concurrent.CompletableFuture.completedFuture(AnvilGUI.Response.text("Nom de règle déjà pris !"));

	        return java.util.concurrent.CompletableFuture.completedFuture(java.util.Collections.singletonList(AnvilGUI.ResponseAction.openInventory(gui.getInventory())));
	    })
	    .open(player);
	}
	
	@SuppressWarnings("deprecation")
	public static void openAnvilForRoleName(RoleConfigurationGUI gui, Player player, Plugin plugin) {	
		new AnvilGUI.Builder()
	    .plugin(plugin)
	    .title("Renommer la rôle")
	    .text("Nouveau nom")
	    .onClickAsync((slot, stateSnapshot) -> {
	        String text = stateSnapshot.getText();
	        
	        if(text.length() > 16) return java.util.concurrent.CompletableFuture.completedFuture(AnvilGUI.Response.text("Nom trop long !"));
	        if(!gui.changeName(text)) return java.util.concurrent.CompletableFuture.completedFuture(AnvilGUI.Response.text("Nom de rôle déjà pris !"));

	        return java.util.concurrent.CompletableFuture.completedFuture(java.util.Collections.singletonList(AnvilGUI.ResponseAction.openInventory(gui.getInventory())));
	    })
	    .open(player);
	}
}
