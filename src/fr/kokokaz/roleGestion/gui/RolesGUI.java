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
import fr.kokokaz.roleGestion.data.RoleData;

public class RolesGUI implements InventoryHolder {
	private final Inventory inv;
	private static int whosOpening;
	private int page;
	BddSync Bdd;
	
	public RolesGUI(int page, int whosOpen, BddSync Bdd) {
		this.Bdd = Bdd;
		this.page = page;
		whosOpening = whosOpen;
        inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Configuration des Rôles");
        setupItems();
    }
	
	private void setupItems() {
		HashMap<String, RoleData> rolesData = Bdd.getRoles();
	    int playerIndex = page*18;
        int slot = 10, skipLoop = 0, index = 0;
		
        ItemStack filler = SelectItemGUI.createItem(Material.GRAY_STAINED_GLASS_PANE, " ");
        
        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36 || i % 9 == 0 || i % 9 == 8) {
                inv.setItem(i, filler);
            }
        }

        for (Map.Entry<String, RoleData> entry : rolesData.entrySet()) {
        		if(skipLoop < playerIndex) { skipLoop++; continue; }
        		if(slot == 17 || slot == 26) slot += 2;
        	
            String roleName = entry.getKey();
            RoleData roleData = Bdd.getRoles().get(roleName);
            int nbRules = roleData.getNbOfRules();
            Material material = roleData.getItemShowed().getType();

            ItemStack item = SelectItemGUI.createItem(material, roleName, "§b" + roleName, "§e Possède " + nbRules + " règles", "§e» Cliquez pour gérer");

            inv.setItem(slot, item);
            index++; slot++;
            if (index == 27) break; 
        }

        if(page != 0) inv.setItem(39, HeadUtils.createCustomHead(HeadUtils.HeadTextures.LEFT_ARROW, "§e§lPage Précédante"));
        if(rolesData.size() > (page+1)*18) inv.setItem(41, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RIGHT_ARROW, "§e§lPage Suivante"));
        inv.setItem(40, HeadUtils.createCustomHead(HeadUtils.HeadTextures.SPACE, ""));
        inv.setItem(0, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RETURN, "§e§lRetour"));
        inv.setItem(43, HeadUtils.createCustomHead(HeadUtils.HeadTextures.PLUS, "§a§lCréation d'un rôle"));
    }
	
    public int getCurrentPage() {
		return page;
    }
	
	public static int getWhosOpening() {
		return whosOpening;
	}

	@Override
    public Inventory getInventory() {
        return inv;
    }
}