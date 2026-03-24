package fr.kokokaz.roleGestion;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import fr.kokokaz.roleGestion.data.BddSync;
import fr.kokokaz.roleGestion.data.RuleData;
import fr.kokokaz.roleGestion.gui.PlayersGUI;
import fr.kokokaz.roleGestion.gui.RoleConfigurationGUI;
import fr.kokokaz.roleGestion.gui.RolesGUI;
import fr.kokokaz.roleGestion.gui.RuleConfigurationGUI;
import fr.kokokaz.roleGestion.gui.RulesGUI;
import fr.kokokaz.roleGestion.gui.SelectItemGUI;
import fr.kokokaz.roleGestion.gui.MainGUI;
import fr.kokokaz.roleGestion.gui.NameConfigurationGUI;
import fr.kokokaz.roleGestion.gui.PlayerConfigurationGUI;

public class InteractionGUI {
	BddSync Bdd;
	private Plugin plugin;
	
	public static class open {
		public static final int 
		PREVIOUS = 0,
		PLAYER = 1,
		ROLE = 2,
		RULE = 3,
		PLAYERCONF = 4,
		ROLECONF = 5,
		RULECONF = 6;
	}
	
	public InteractionGUI(BddSync Bdd, Plugin plugin) {
		this.Bdd = Bdd;
		this.plugin = plugin;
	}
	
    public void MainGuiInteract(Player player, String itemName) {
        switch (itemName) {
            case "Joueurs" :
            		player.openInventory(new PlayersGUI(0, Bdd).getInventory()); 
            		break;
            	case "Rôles" :
            		player.openInventory(new RolesGUI(0, 0, Bdd).getInventory());	
            		break;
            	case "Règles" :
            		player.openInventory(new RulesGUI(0, 0, Bdd).getInventory()); 	
            		break;
        	}
    	}
    
    public void SelectItemGuiInteract(SelectItemGUI gui, Player player, String itemName) {
    		switch(gui.getWhoOpen()) {
    			case open.RULECONF :
    				RuleConfigurationGUI ruleGUI = gui.getRuleGUI();
    				
    				if(gui.isItemShowed()) ruleGUI.setShowedItem(Material.matchMaterial(itemName));
    				else ruleGUI.setItem(Material.matchMaterial(itemName));

    				player.openInventory(gui.getRuleGUI().getInventory());
    				break;
    			case open.ROLECONF :
    				RoleConfigurationGUI roleGUI = gui.getRoleGUI();
    				
    				roleGUI.setItem(Material.matchMaterial(itemName));
    				
    				player.openInventory(roleGUI.getInventory());
    				break;
    		}
    }
    
    public void PlayerConfGuiInteract(PlayerConfigurationGUI gui, Player player, String itemName) {
    		switch(itemName) {
    			case "Retour" :
    				player.openInventory(new PlayersGUI(gui.getPlayerGUIPage(), Bdd).getInventory());
    				break;
    			case "Ajouter un rôle" :
    				break;
    			case "" : //Clique dans le vide
    				break;
    			default :
    				player.openInventory(new RoleConfigurationGUI(itemName, 0, 0, open.PLAYERCONF, Bdd, gui).getInventory());
    				break;
    		}
    }
    
    public void RuleConfGuiInteract(RuleConfigurationGUI gui, Player player, String itemName) {
    		int  whoOpen = gui.getWhosOpen();
		int  whoPage = gui.getWhosPage();
		
    		switch (itemName) {
            case "Ne peut pas" : case "Peut" :
            		gui.switchCanOrNot();
            		break;
            	case "Casser" : case "Placer" : case "Crafter" :
            		gui.switchAction();
            		break;
            	case "Configuration du nom" :
            		NameConfigurationGUI.openAnvilForRoleName(gui, player, plugin);
            		break;
            	case "Item / Block" :
            		player.openInventory(new SelectItemGUI(gui, false).getInventory());
            		break;
            	case "Changer l'icone" :
            		player.openInventory(new SelectItemGUI(gui, true).getInventory());
            		break;
            case "Creer" :
            		gui.add(); 		
            		openLast(player, whoOpen, whoPage, gui);
            		break;
            	case "Supprimer" : case "Retirer" :
            		player.closeInventory(); gui.delete();
            		openLast(player, whoOpen, whoPage, gui);
            		break;
            	case "Sauvegarder" :
            		gui.save();
            		openLast(player, whoOpen, whoPage, gui);
            		break;
            	case "Retour" :
            		openLast(player, whoOpen, whoPage, gui);
            		break;
    			case "": //Clique dans le vide
    				break;
        	}
    }
     
    public void RoleConfGuiInteract(RoleConfigurationGUI gui, Player player, String itemName) {
    		String currentRole = gui.getRoleName();
    		int currentPage = gui.getCurrentPage();
    		PlayerConfigurationGUI playerGUI = gui.getPlayerGUI();
    		int  whoOpen = gui.getWhosOpen();
    		int  whoPage = gui.getWhosPage();
    		
    		switch (itemName) {
    			case "Page Précédante" :
    				player.openInventory(new RoleConfigurationGUI(currentRole, currentPage-1, whoPage, open.ROLE, Bdd, playerGUI).getInventory());
    				break;
    			case "Page Suivante" :
    				player.openInventory(new RoleConfigurationGUI(currentRole, currentPage+1, whoPage, open.ROLE, Bdd, playerGUI).getInventory());
    				break;
            	case "Configuration du nom" :
            		NameConfigurationGUI.openAnvilForRoleName(gui, player, plugin);
            		break;
            	case "Changer l'icone" :
            		player.openInventory(new SelectItemGUI(gui).getInventory());
            		break;
            	case "Créer" :
            		gui.add();
            		openLast(player, whoOpen, whoPage, gui);
            		break;
            	case "Supprimer" : case "Retirer" :
            		player.closeInventory(); gui.delete();
            		openLast(player, whoOpen, whoPage, gui);
            		break;
            	case "Sauvegarder" :
            		gui.save();
            		openLast(player, whoOpen, whoPage, gui);
            		break;
            	case "Retour" :
            		openLast(player, whoOpen, whoPage, gui);
            		break;
    			case "" : //Clique dans le vide
    				break;
            	default :
            		player.openInventory(new RuleConfigurationGUI(itemName, Bdd, open.ROLE, currentPage, gui).getInventory());
            		break;
        	}
    }
      	
    public void PlayersGuiInteract(int currentPage, Player player, String itemName) {
    		switch(itemName) {
    			case "Page Suivante" :
    				player.openInventory(new PlayersGUI(currentPage+1, Bdd).getInventory());
    				break;
    			case "Page Précédante" :
    				player.openInventory(new PlayersGUI(currentPage-1, Bdd).getInventory());
    				break;
    			case "" : //Clique dans le vide
    				break;
    			case "Retour" :
    				player.openInventory(new MainGUI().getInventory());
    				break;
    			default :
    				player.openInventory(new PlayerConfigurationGUI(itemName, currentPage, Bdd).getInventory());
    				break;
    		}
    }
    
    public void RolesGuiInteract(int currentPage, Player player, String itemName) {
		switch(itemName) {
			case "Page Suivante" :
				player.openInventory(new RolesGUI(currentPage+1, 0, Bdd).getInventory());
				break;
			case "Page Précédante" :
				player.openInventory(new RolesGUI(currentPage-1, 0, Bdd).getInventory());
				break;
			case "Retour" :
				player.openInventory(new MainGUI().getInventory());
				break;
			case "" : //Clique dans le vide
				break;
			default :
				player.openInventory(new RoleConfigurationGUI(itemName, 0, currentPage, open.ROLE, Bdd, null).getInventory());
				break;
		}
    }
    
    public void RulesGuiInteract(int currentPage, Player player, String itemName) {
		switch(itemName) {
			case "Page Suivante" :
				player.openInventory(new RulesGUI(currentPage+1, 0, Bdd).getInventory());
				break;
			case "Page Précédante" :
				player.openInventory(new RulesGUI(currentPage-1, 0, Bdd).getInventory());
				break;
			case "Retour" :
				player.openInventory(new MainGUI().getInventory());
				break;
			case "" : //Clique dans le vide
				break;
			default :
				player.openInventory(new RuleConfigurationGUI(itemName, Bdd, open.RULE, currentPage, null).getInventory());
				break;
		}
    }
    
    private void openLast(Player player, int whoOpen, int whoPage, RoleConfigurationGUI gui) {
		switch(whoOpen) {
			case open.ROLE :
				player.openInventory(new RolesGUI(whoPage, open.PREVIOUS, Bdd).getInventory());
				break;
			case open.PLAYERCONF :
				player.openInventory(gui.getPlayerGUI().getInventory());
			break;
		}
    }

    private void openLast(Player player, int whoOpen, int whoPage, RuleConfigurationGUI gui) {
		switch(whoOpen) {
			case open.RULE :
				player.openInventory(new RulesGUI(whoPage, open.PREVIOUS, Bdd).getInventory());
				break;
			case open.ROLECONF :
				player.openInventory(gui.getRoleGUI().getInventory());
				break;
		}
    }
}