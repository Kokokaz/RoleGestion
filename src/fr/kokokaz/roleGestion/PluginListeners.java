package fr.kokokaz.roleGestion;

import org.bukkit.ChatColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import fr.kokokaz.roleGestion.data.BddSync;
import fr.kokokaz.roleGestion.gui.MainGUI;
import fr.kokokaz.roleGestion.gui.PlayerConfigurationGUI;
import fr.kokokaz.roleGestion.gui.PlayersGUI;
import fr.kokokaz.roleGestion.gui.RoleConfigurationGUI;
import fr.kokokaz.roleGestion.gui.RolesGUI;
import fr.kokokaz.roleGestion.gui.RuleConfigurationGUI;
import fr.kokokaz.roleGestion.gui.RulesGUI;
import fr.kokokaz.roleGestion.gui.SelectItemGUI;

public class PluginListeners implements Listener {
	private BddSync Bdd;
	private InteractionGUI interact;
	
	public static void openGUI(Player player) {
		player.openInventory(new MainGUI().getInventory());
        	player.playSound(player.getLocation(), Sound.BLOCK_CHEST_OPEN, 1f, 1.2f);
	}

    public PluginListeners(Plugin plugin) {
    		Bdd = new BddSync();
    		interact = new InteractionGUI(Bdd, plugin);
    }
    
    	@EventHandler
    	public void onMenuClick(InventoryClickEvent event) {
    		if (event.getCurrentItem() == null) return;
    		ItemStack itemClicked = event.getCurrentItem();
    		Player player = (Player) event.getWhoClicked();
    		String itemName = ChatColor.stripColor(itemClicked.getItemMeta().getDisplayName());
    		String itemID = ChatColor.stripColor(itemClicked.getType().name());
    		InventoryHolder GUI = event.getInventory().getHolder();
    		
    		if(" ".equals(itemName)) itemName = "";
    		if(" ".equals(itemID)) itemID = "";
    		
    		if (GUI instanceof MainGUI) { //0
    			interact.MainGuiInteract(player, itemName);
    			event.setCancelled(true);
    			
    		} else if (GUI instanceof RulesGUI) {
    			RulesGUI gui = (RulesGUI) GUI;
            interact.RulesGuiInteract(gui.getCurrentPage(), player, itemName);
            event.setCancelled(true);
            
    		} else if (GUI instanceof RolesGUI) {
    			RolesGUI gui = (RolesGUI) GUI;
    			interact.RolesGuiInteract(gui.getCurrentPage(), player, itemName);
    			event.setCancelled(true);
    			
    		} else if (GUI instanceof PlayersGUI) {
    			PlayersGUI gui = (PlayersGUI) GUI;
    			interact.PlayersGuiInteract(gui.getCurrentPage(), player, itemName);   			
    			event.setCancelled(true);
    			
    		} else if (GUI instanceof RoleConfigurationGUI) {
    			RoleConfigurationGUI gui = (RoleConfigurationGUI) GUI;
    			interact.RoleConfGuiInteract(gui, player, itemName);   			
    			event.setCancelled(true);
    			
    		} else if (GUI instanceof RuleConfigurationGUI) {
    			RuleConfigurationGUI gui = (RuleConfigurationGUI) GUI;
    			interact.RuleConfGuiInteract(gui, player, itemName);
    			event.setCancelled(true);
    			
    		} else if (GUI instanceof PlayerConfigurationGUI) { //0
    			PlayerConfigurationGUI gui = (PlayerConfigurationGUI) GUI;
    			interact.PlayerConfGuiInteract(gui, player , itemName);
    			event.setCancelled(true);
    			
    		} else if (GUI instanceof SelectItemGUI) {
    			SelectItemGUI gui = (SelectItemGUI) GUI;
    			interact.SelectItemGuiInteract(gui, player, itemID);
    			event.setCancelled(true);
    		}
    	}
}