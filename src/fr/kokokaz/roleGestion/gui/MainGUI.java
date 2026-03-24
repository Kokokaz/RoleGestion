package fr.kokokaz.roleGestion.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public class MainGUI implements InventoryHolder {

    private final Inventory inv;

    public MainGUI() {
        inv = Bukkit.createInventory(this, 45, ChatColor.DARK_GRAY + "» " + ChatColor.BLACK + "Menu Principal");
        setupItems();
    }

    private void setupItems() {
        ItemStack filler = SelectItemGUI.createItem(Material.GRAY_STAINED_GLASS_PANE, " ");
        for (int i = 0; i < 45; i++) {
            if (i < 9 || i >= 36 || i % 9 == 0 || i % 9 == 8) {
                inv.setItem(i, filler);
            }
        }

        inv.setItem(20, SelectItemGUI.createItem(Material.PLAYER_HEAD, "§b§lJoueurs", "§7Gérez les membres du serveur.", "", "§e» Cliquez pour ouvrir"));
        inv.setItem(22, SelectItemGUI.createItem(Material.NETHERITE_CHESTPLATE, "§6§lRôles", "§7Configuration des permissions.", "", "§e» Cliquez pour ouvrir"));
        inv.setItem(24, SelectItemGUI.createItem(Material.BOOK, "§4§lRègles", "§7Le règlement intérieur.", "", "§e» Cliquez pour ouvrir"));
    }

    @Override
    public Inventory getInventory() {
        return inv;
    }
}