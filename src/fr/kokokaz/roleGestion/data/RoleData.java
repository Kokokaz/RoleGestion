package fr.kokokaz.roleGestion.data;

import java.util.ArrayList;

import org.bukkit.inventory.ItemStack;

public class RoleData {
	private ArrayList<String> rulesName;
	private ItemStack itemShowed;
	
	public void setRules(ArrayList<String> rulesName) {
		this.rulesName = rulesName;
	}
	
	public void addRule(String ruleName) {
		if(!rulesName.contains(ruleName))
			rulesName.add(ruleName);
	}
	
	public void removeRule(String ruleName) {
		if(rulesName.contains(ruleName))
			rulesName.remove(rulesName.indexOf(ruleName));
	}
	
	public ArrayList<String> getRules() {
		return rulesName;
	}
	
	public ItemStack getItemShowed() {
		return itemShowed;
	}
	
	public int getNbOfRules() {
		return rulesName.size();
	}
	
	public RoleData(ItemStack itemShowed,  ArrayList<String> rulesName) {
		this.itemShowed = itemShowed;
		this.rulesName = rulesName;
	}
}
