package fr.kokokaz.roleGestion.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

import fr.kokokaz.roleGestion.HeadUtils;
import fr.kokokaz.roleGestion.InteractionGUI;
import fr.kokokaz.roleGestion.data.BddSync;
import fr.kokokaz.roleGestion.data.RuleData;

public class RuleConfigurationGUI implements InventoryHolder {
	private final Inventory inv;
	private int whoOpen;
	private RoleConfigurationGUI roleGUI;
	private int whoPage;
	private String ruleName;
	private int dataAction;
	private boolean dataCoN;
	private Material item;
	private Material itemShowed;
	BddSync Bdd;
	
	public RuleConfigurationGUI(String ruleName, BddSync Bdd, int whoOpen, int whoPage, RoleConfigurationGUI roleGUI) {
		this.Bdd = Bdd;
		this.whoOpen = whoOpen;
		this.ruleName = ruleName;
		this.roleGUI = roleGUI;
		this.whoPage = whoPage;
 
        if(ruleName == "Création d'une règle") {
        		inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Création d'une règle"); 
        		setupItems();
        } else {
        		inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Conf. règle : " + ruleName);
        		setupItems(ruleName);
        }
	}

	public boolean changeName(String name) {
		if(Bdd.getRule(name) != null) return false;
		
		ruleName = name;
		inv.setItem(38, HeadUtils.createCustomHead(HeadUtils.HeadTextures.NAME, "§e§lConfiguration du nom", "§lTemp. : " + name));
		
		return true;
	}
	
	private void setupItems() {
		item = Material.BARRIER;
		itemShowed = Material.BARRIER;
		
		filler();
		setCoN(true);
        setAction(0);
        setItem(item);
        setShowedItem(itemShowed);
        setValidate(true);
        setDelete();
	}
	
	private void setupItems(String ruleName) {
		RuleData ruleData = Bdd.getRule(ruleName);
		
		dataCoN = ruleData.getCanOrNot();
		dataAction = ruleData.getAction();
		item = ruleData.getItem().getType();
		itemShowed = ruleData.getItemShowed().getType();
		
		filler();
		setCoN(dataCoN);
        setAction(dataAction);
        setItem(item);
        setShowedItem(itemShowed);
        setValidate(false);
        setDelete();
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
		Bdd.getRule(ruleName).setData(new ItemStack(itemShowed), new ItemStack(item), dataCoN, dataAction);
		Bdd.save();
	}
	
	public void add() {
		RuleData ruleData = new RuleData(new ItemStack(itemShowed), new ItemStack(item), dataCoN, dataAction);
		Bdd.addRule(ruleData, ruleName);
		save();
	}
	
	public void delete() {
		switch(whoOpen) {
			case InteractionGUI.open.ROLE:
				Bdd.removeRule(ruleName);
				break;
			case InteractionGUI.open.ROLECONF:
				Bdd.getRole(roleGUI.getRoleName()).removeRule(ruleName);
				break;
		} save();
	}
	
	public int getWhosOpen() {
		return whoOpen;
	}
	
	public RoleConfigurationGUI getRoleGUI() {
		return roleGUI;
	}
	
	public String getRuleName() {
		return ruleName;
	}
	
	public int getWhosPage() {
		return whoPage;
	}
	
	public void switchCanOrNot() {
		if(dataCoN) dataCoN = false;
		else dataCoN = true;
		setCoN(dataCoN);
	}
	
	public void switchAction() {
		if(dataAction == 2) dataAction = 0;
		else dataAction++;
		setAction(dataAction);
	}
	
	private void setValidate(boolean b) {
		String text = "";
		
		if(b) text = "Créer";
		else text = "Sauvegarder";
		
		inv.setItem(43, HeadUtils.createCustomHead(HeadUtils.HeadTextures.CHECK, "§e§l" + text));
	}
	
	private void setDelete() {
		switch(whoOpen) {
			case InteractionGUI.open.RULE:
				inv.setItem(37, HeadUtils.createCustomHead(HeadUtils.HeadTextures.CROSS, "§c§lSupprimer"));
				break;
			case InteractionGUI.open.ROLECONF:
				inv.setItem(37, HeadUtils.createCustomHead(HeadUtils.HeadTextures.CROSS, "§c§lRetirer"));
				break;
		}
	}
	
	public void setItem(Material item) {
		this.item = item;
		inv.setItem(24, SelectItemGUI.createItem(item, "Item / Block"));
	}
	
	public void setShowedItem(Material item) {
		itemShowed = item;
		inv.setItem(8, SelectItemGUI.createItem(itemShowed, "§e§lChanger l'icone"));
	}
	
	private void setCoN(boolean con) {
		inv.setItem(20, HeadUtils.createCustomHead(getSwitchHead(con), "§e§l" + getCoN(con), " Possibilité de faire l'action."));
	}
	
	private void setAction(int action) {
		switch(action) {
			case 0: 
				inv.setItem(22, SelectItemGUI.createItem(Material.COPPER_PICKAXE, "§e§l" + getAction(action), "§7 un Item / Block."));
				break;
			case 1:
				inv.setItem(22, SelectItemGUI.createItem(Material.TURTLE_SCUTE, "§e§l" + getAction(action), "§7 un Item / Block."));
				break;
			case 2:
				inv.setItem(22, SelectItemGUI.createItem(Material.CRAFTING_TABLE, "§e§l" + getAction(action), "§7 un Item / Block."));
				break;
		}
	}
	
	private String getAction(int action) {
		String data = "";
		switch(action) {
			case 0: return data + "Casser";
			case 1: return data + "Placer";
			case 2: return data + "Crafter";
			default : return "Erreur";
		}
	}
	
	private String getCoN(boolean CoN) {
		return CoN ? "Peut" : "Ne peut pas";
	}
	
	private String getSwitchHead(boolean CoN) {
		return CoN ? HeadUtils.HeadTextures.SWITCH_ON : HeadUtils.HeadTextures.SWITCH_OFF;
	}
	
	@Override
    public Inventory getInventory() {
        return inv;
    }
}