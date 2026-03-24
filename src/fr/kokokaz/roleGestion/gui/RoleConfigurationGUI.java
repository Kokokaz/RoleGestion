package fr.kokokaz.roleGestion.gui;

import java.util.ArrayList;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import fr.kokokaz.roleGestion.HeadUtils;
import fr.kokokaz.roleGestion.InteractionGUI;
import fr.kokokaz.roleGestion.data.BddSync;
import fr.kokokaz.roleGestion.data.RoleData;
import fr.kokokaz.roleGestion.data.RuleData;

public class RoleConfigurationGUI implements InventoryHolder {
	private final Inventory inv;
	private int whoOpen;
	private int whoPage;
	private int page;
	private String roleName;
	private PlayerConfigurationGUI playerGUI;
	private Material itemShowed;
	BddSync Bdd;
	
	public RoleConfigurationGUI(String roleName, int page, int whosPage, int whosOpen, BddSync Bdd, PlayerConfigurationGUI playerGUI) {
		this.Bdd = Bdd;
		this.page = page;
		this.whoPage = whosPage;
		this.playerGUI = playerGUI;
		this.roleName = roleName;
		this.whoOpen = whosOpen;

        if(roleName == "Création d'un rôle") {
    			inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Création d'un rôle"); 
    			setupItems();
        } else {
    			inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Conf. rôle : " + roleName); 
    			setupItems(roleName);
        }
    }
	
	public boolean changeName(String name) {
		if(Bdd.getRole(name) != null) return false;
		
		roleName = name;
		inv.setItem(38, HeadUtils.createCustomHead(HeadUtils.HeadTextures.NAME, "§e§lConfiguration du nom", "§lTemp. : " + name));
		
		return true;
	}
	
	private void setupItems() {
		itemShowed = Material.BARRIER;
		
		filler();
		setValidate(true);
		setArrow();
		setItem(itemShowed);
		setDelete();
	}
	
    private void setupItems(String roleName) {
		RoleData roleData = Bdd.getRole(roleName);
		
		itemShowed = roleData.getItemShowed().getType();
    	
        filler();
        showRules();
        setValidate(false);
        setItem(itemShowed);
        setArrow();
        setDelete();
    }
    
    private void setArrow() {
    		if(page != 0) inv.setItem(39, HeadUtils.createCustomHead(HeadUtils.HeadTextures.LEFT_ARROW, "§e§lPage Précédante"));
    		inv.setItem(40, HeadUtils.createCustomHead(HeadUtils.HeadTextures.SPACE, ""));
    		if(Bdd.getRole(roleName).getNbOfRules() > (page+1)*18) inv.setItem(41, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RIGHT_ARROW, "§e§lPage Suivante"));
    }
    
	private void setValidate(boolean b) {
		String text = "";
		
		if(b) text = "Créer";
		else text = "Sauvegarder";
		
		inv.setItem(43, HeadUtils.createCustomHead(HeadUtils.HeadTextures.CHECK, "§e§l" + text));
	}
    
	private void setDelete() {
		switch(whoOpen) {
			case InteractionGUI.open.ROLE:
				inv.setItem(37, HeadUtils.createCustomHead(HeadUtils.HeadTextures.CROSS, "§c§lSupprimer"));
				break;
			case InteractionGUI.open.PLAYERCONF:
				inv.setItem(37, HeadUtils.createCustomHead(HeadUtils.HeadTextures.CROSS, "§c§lRetirer"));
				break;
		}
	}
	
	public void setItem(Material itemShowed) {
		this.itemShowed = itemShowed;
		inv.setItem(8, SelectItemGUI.createItem(itemShowed, "Changer l'icone"));
	}
    
    private void showRules() {
    		ArrayList<String> rulesData = Bdd.getRole(roleName).getRules();
    		int playerIndex = page*18;
    		int slot = 10, skipLoop = 0, index = 0;
    		
    		for (String ruleName : rulesData) {
			if(skipLoop < playerIndex) { skipLoop++; continue; }
			if(slot == 17 || slot == 26) slot += 2;

    			RuleData ruleData = Bdd.getRules().get(ruleName);
    			int ruleAction = ruleData.getAction();
    			boolean CoN = ruleData.getCanOrNot();
    			Material material = ruleData.getItemShowed().getType();

            ItemStack item = SelectItemGUI.createItem(material, ruleName, "§b" + ruleName, "§e Possède l'action :", getAction(ruleAction, CoN), "§e» Cliquez pour gérer");

    			inv.setItem(slot, item);
    			index++; slot++;
    			if (index == 27) break; 
		}
    }
    
    private void filler() {
		ItemStack filler = SelectItemGUI.createItem(Material.GRAY_STAINED_GLASS_PANE, " ");
	    
		for (int i = 0; i < 45; i++) {
			if (i < 9 || i >= 36 || i % 9 == 0 || i % 9 == 8) {
				inv.setItem(i, filler);
			}
		}
		
		inv.setItem(38, HeadUtils.createCustomHead(HeadUtils.HeadTextures.NAME, "§e§lConfiguration du nom"));
		inv.setItem(0, HeadUtils.createCustomHead(HeadUtils.HeadTextures.RETURN, "§e§lRetour"));
	}
    
	public void save() {
		//Bdd.getRole(roleName).setData(new ItemStack(itemShowed), new ItemStack(item), dataCoN, dataAction);
		Bdd.save();
	}
	
	public void add() {
		RoleData roleData = new RoleData(new ItemStack(itemShowed), new ArrayList<String>());
		Bdd.addRole(roleData, roleName);
		save();
	}
    
	public void delete() {
		switch(whoOpen) {
			case InteractionGUI.open.ROLE:
				Bdd.removeRole(roleName);
				break;
			case InteractionGUI.open.ROLECONF:
				Bdd.getPlayer(playerGUI.getPlayerName()).removeRole(roleName);
				break;
		} save();
	}
    
    public int getCurrentPage() {
    		return page;
    }
    
	public String getRoleName() {
		return roleName;
	}
	
	public PlayerConfigurationGUI getPlayerGUI() {
		return playerGUI;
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
    
    public int getWhosPage() {
    		return whoPage;
    }
	
	public int getWhosOpen() {
		return whoOpen;
	}
	
	@Override
    public Inventory getInventory() {
        return inv;
    }
}