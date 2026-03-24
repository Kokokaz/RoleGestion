package fr.kokokaz.roleGestion.gui;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import fr.kokokaz.roleGestion.HeadUtils;
import fr.kokokaz.roleGestion.data.BddSync;
import fr.kokokaz.roleGestion.data.PlayerData;

public class PlayersGUI implements InventoryHolder {
	private final Inventory inv;
	private int page;
	BddSync Bdd;
	
	public PlayersGUI(int page, BddSync Bdd) {
		this.Bdd = Bdd;
		this.page = page;
        inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Configuration des Joueurs");
        setupItems();
    }
    
	private void setupItems() {
		HashMap<String, PlayerData> playersData = Bdd.getPlayers();
	    int playerIndex = page*18;
        int slot = 10, skipLoop = 0, index = 0;
		
        ItemStack filler = SelectItemGUI.createItem(Material.GRAY_STAINED_GLASS_PANE, " ");
        
        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36 || i % 9 == 0 || i % 9 == 8) {
                inv.setItem(i, filler);
            }
        }
        
        for (Map.Entry<String, PlayerData> entry : playersData.entrySet()) {
        		if(skipLoop < playerIndex) { skipLoop++; continue; }
        		if(slot == 17 || slot == 26) slot += 2;
        	
            String playerName = entry.getKey();
            int nbRoles = entry.getValue().getNbOfRoles();

            ItemStack head = HeadUtils.getPlayerHead(playerName, "§b" + playerName, "§e Possède " + nbRoles + " rôles", "§e» Cliquez pour gérer");

            inv.setItem(slot, head);
            index++; slot++;
            if (index == 27) break; 
        }

        if(page != 0) inv.setItem(39, HeadUtils.createCustomHead(HeadUtils.HeadTextures.LEFT_ARROW, "§e§lPage Précédante"));
        inv.setItem(0, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RETURN, "§e§lRetour"));
        inv.setItem(40, HeadUtils.createCustomHead(HeadUtils.HeadTextures.SPACE, ""));
        if(playersData.size() > (page+1)*18) inv.setItem(41, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RIGHT_ARROW, "§e§lPage Suivante"));
    }
	
    public int getCurrentPage() {
		return page;
    }
	
	@Override
    public Inventory getInventory() {
        return inv;
    }
}
