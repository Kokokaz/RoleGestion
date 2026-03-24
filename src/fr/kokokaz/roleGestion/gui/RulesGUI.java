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
import fr.kokokaz.roleGestion.data.RuleData;

public class RulesGUI implements InventoryHolder {
	private final Inventory inv;
	private int page;
	private static int whosOpening;
	BddSync Bdd;
	
	public RulesGUI(int page, int whosOpen, BddSync Bdd) {
		this.Bdd = Bdd;
		this.page = page;
        inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Configuration des Règles");
        setupItems();
    }
	
	private void setupItems() {
		HashMap<String, RuleData> rulesData = Bdd.getRules();
	    int playerIndex = page*18;
        int slot = 10, skipLoop = 0, index = 0;
		
        ItemStack filler = SelectItemGUI.createItem(Material.GRAY_STAINED_GLASS_PANE, " ");
        
        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36 || i % 9 == 0 || i % 9 == 8) {
                inv.setItem(i, filler);
            }
        }

        for (Map.Entry<String, RuleData> entry : rulesData.entrySet()) {
        		if(skipLoop < playerIndex) { skipLoop++; continue; }
        		if(slot == 17 || slot == 26) slot += 2;
        	
            String ruleName = entry.getKey();
			RuleData ruleData = Bdd.getRules().get(ruleName);
			int ruleAction = ruleData.getAction();
			boolean CoN = ruleData.getCanOrNot();
			Material material = ruleData.getItemShowed().getType();

            ItemStack item = SelectItemGUI.createItem(material, ruleName, "§b" + ruleName, "§e Possède l'action " + getAction(ruleAction, CoN), "§e» Cliquez pour gérer");

            inv.setItem(slot, item);
            index++; slot++;
            if (index == 27) break; 
        }
        
        if(page != 0) inv.setItem(39, HeadUtils.createCustomHead(HeadUtils.HeadTextures.LEFT_ARROW, "§e§lPage Précédante"));
        if(rulesData.size() > (page+1)*18) inv.setItem(41, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RIGHT_ARROW, "§e§lPage Suivante"));
        inv.setItem(40, HeadUtils.createCustomHead(HeadUtils.HeadTextures.SPACE, ""));
        inv.setItem(0, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RETURN, "§e§lRetour"));
        inv.setItem(43, HeadUtils.createCustomHead(HeadUtils.HeadTextures.PLUS, "§a§lCréation d'une règle"));
    }
	
    private String getAction(int entry, boolean CoN) {
		String data = "";
		if(CoN) data += "Impossible";
		else data += "Possible";
		switch(entry) {
			case 0: return data + " de casser";
			case 1: return data + " de poser";
			case 2: return data + " de crafter";
			default : return "Erreur";
		}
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