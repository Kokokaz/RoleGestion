package fr.kokokaz.roleGestion.data;

import org.bukkit.inventory.ItemStack;

public class RuleData {
	private ItemStack itemShowed;
	private ItemStack item;
	private boolean CoN;
	private int action;
	
	public int getAction() {
		return action;
	}
	
	public boolean getCanOrNot() {
		return CoN;
	}
	
	public ItemStack getItem() {
		return item;
	}
	
	public ItemStack getItemShowed() {
		return itemShowed;
	}
	
	public void setData(ItemStack itemShowed, ItemStack item, boolean CoN, int action) {
		this.itemShowed = itemShowed;
		this.item = item;
		this.action = action;
		this.CoN = CoN;
	}
	
	public void setItem(ItemStack item) {
		this.item = item;
	}
	
	public RuleData(ItemStack itemShowed, ItemStack item, boolean CoN, int action) {
		this.itemShowed = itemShowed;
		this.item = item;
		this.action = action;
		this.CoN = CoN;
	}
}
