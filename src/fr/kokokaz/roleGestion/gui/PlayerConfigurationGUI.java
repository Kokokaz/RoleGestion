package fr.kokokaz.roleGestion.gui;

import java.util.ArrayList;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import fr.kokokaz.roleGestion.HeadUtils;
import fr.kokokaz.roleGestion.data.BddSync;
import fr.kokokaz.roleGestion.data.RoleData;

public class PlayerConfigurationGUI implements InventoryHolder {
    private final Inventory inv;
    BddSync Bdd;
    private String playerName;
    private int playerGUIPage;

    public PlayerConfigurationGUI(String playerName, int playerGUIPage, BddSync Bdd) {
    		this.Bdd = Bdd;
    		this.playerName = playerName;
    		this.playerGUIPage = playerGUIPage;
    		
        inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Menu Principal");
        setupItems(playerName);
    }
    
    public int getPlayerGUIPage() {
    		return playerGUIPage;
    }

    private void setupItems(String playerName) { 		
    		ArrayList<String> rolesData = Bdd.getPlayer(playerName).getRoles();

        int slot = 10, index = 0;
		
        ItemStack filler = SelectItemGUI.createItem(Material.GRAY_STAINED_GLASS_PANE, " ");
        
        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36 || i % 9 == 0 || i % 9 == 8) {
                inv.setItem(i, filler);
            }
        }

        for (String roleName : rolesData) {
        		if(slot == 17 || slot == 26) slot += 2;

        		RoleData roleData = Bdd.getRoles().get(roleName);
            int nbRules = roleData.getNbOfRules();
            Material material = roleData.getItemShowed().getType();

            ItemStack item = SelectItemGUI.createItem(material, roleName, "§b" + roleName, "§e Possède " + nbRules + " règles", "§e» Cliquez pour gérer");

            inv.setItem(slot, item);
            index++; slot++;
            if (index == 27) break; 
        }

        inv.setItem(43, HeadUtils.createCustomHead(HeadUtils.HeadTextures.PLUS, "§a§lAjout d'un rôle"));
        inv.setItem(0, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RETURN, "§e§lRetour"));
    }

    
    public String getPlayerName() {
    		return playerName;
    }

    @Override
    public Inventory getInventory() {
        return inv;
    }
}