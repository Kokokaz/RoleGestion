package fr.kokokaz.roleGestion.gui;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import fr.kokokaz.roleGestion.HeadUtils;
import fr.kokokaz.roleGestion.InteractionGUI.open;

public class SelectItemGUI implements InventoryHolder{
	private int page;
	private final Inventory inv;
	RuleConfigurationGUI ruleGui;
	RoleConfigurationGUI roleGui;
	private int whoOpen;
	private boolean itemShowed;
	
	public SelectItemGUI(RuleConfigurationGUI gui, boolean itemShowed) {
		this.ruleGui = gui;
		this.whoOpen = open.RULECONF;
		this.itemShowed = itemShowed;
		
        inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Sélection de l'item");
        setupItems();
    }
	
	public SelectItemGUI(RoleConfigurationGUI gui) {
		this.roleGui = gui;
		this.whoOpen = open.ROLECONF;
		
        inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Sélection de l'item");
        setupItems();
    }
	
	private void setupItems() {
		inv.setItem(20, new ItemStack(Material.IRON_GOLEM_SPAWN_EGG));
		inv.setItem(22, new ItemStack(Material.GOLDEN_CARROT));
		inv.setItem(24, new ItemStack(Material.CHEST));
	}
	
	public static ItemStack createItem(Material mat, String name, String... lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        List<String> list = new ArrayList<>();
        for (String s : lore) list.add(s);
        meta.setLore(list);
        item.setItemMeta(meta);
        return item;
    }
	
	public RoleConfigurationGUI getRoleGUI() {
		return roleGui;
	}
	
	public RuleConfigurationGUI getRuleGUI() {
		return ruleGui;
	}
	
	public boolean isItemShowed() {
		return itemShowed;
	}
	
	public int getWhoOpen() {
		return whoOpen;
	}
	
	public int getCurrentPage() {
		return page;
    }

	@Override
	public Inventory getInventory() {
		return inv;
	}
}
