package fr.kokokaz.roleGestion.data;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;

import fr.kokokaz.roleGestion.Main;

public class BddSync {
	private HashMap<String, PlayerData> playersData;
	private HashMap<String, RoleData> rolesData;
	private HashMap<String, RuleData> rulesData;
    Path path = Main.getInstance().getDataFolder().toPath().resolve("bdd.json");
	
	private void readJson() {
	    createPath();
	    
	    File file = new File(path.toString());
	    
	    try (FileReader reader = new FileReader(file)) {
	    		JsonObject JsonData = JsonParser.parseReader(reader).getAsJsonObject();

			JsonArray JsonPlayersData = JsonData.getAsJsonArray("players");
			JsonArray JsonRolesData = JsonData.getAsJsonArray("roles");
			JsonArray JsonRulesData = JsonData.getAsJsonArray("rules");
			
			for (JsonElement pElement : JsonPlayersData) {
			    JsonObject player = pElement.getAsJsonObject();
			    
			    JsonArray roles = player.getAsJsonArray("roles");
			    String playerName = player.get("name").getAsString();
			    
			    PlayerData playerData = new PlayerData(toArrayList(roles));
			    addPlayer(playerData, playerName);  
			}

			for (JsonElement rElement : JsonRolesData) {
			    JsonObject role = rElement.getAsJsonObject();
			    
			    JsonArray rules = role.getAsJsonArray("rules");
			    String roleName = role.get("name").getAsString();
			    String itemShowed = role.get("itemShowed").getAsString();
			    
			    RoleData roleData = new RoleData(getItemFromName(itemShowed), toArrayList(rules));   
			    addRole(roleData, roleName);
			}

			for (JsonElement ruElement : JsonRulesData) {
			    JsonObject rule = ruElement.getAsJsonObject();

			    String ruleName = rule.get("name").getAsString();
			    boolean con = rule.get("con").getAsBoolean();
			    int action = rule.get("action").getAsInt();
			    String item = rule.get("item").getAsString();
			    String itemShowed = rule.get("itemShowed").getAsString();
			    
				RuleData ruleData = new RuleData(getItemFromName(itemShowed), getItemFromName(item), con, action);
				addRule(ruleData, ruleName);
			}
		} catch (JsonSyntaxException | IOException e) {
			e.printStackTrace();
		}
	}
	
	public void save() {
	    JsonObject jsonFile = new JsonObject();
	    JsonArray playersArray = new JsonArray();
	    JsonArray rolesArray = new JsonArray();
	    JsonArray rulesArray = new JsonArray();

	    playersData.forEach((name, data) -> {
	    		JsonObject player = new JsonObject();
	    		JsonArray playerRoles = new JsonArray();
	    		
	    		player.addProperty("name", name);
	        
	        data.getRoles().forEach(playerRoles::add);
	        player.add("roles", playerRoles);
	        
	        playersArray.add(player);
	    }); jsonFile.add("players", playersArray);

	    rolesData.forEach((name, data) -> {
	        JsonObject role = new JsonObject();
	        JsonArray roleRules = new JsonArray();
	        
	        role.addProperty("name", name);
	        role.addProperty("itemShowed", data.getItemShowed().getType().name());
	        
	        data.getRules().forEach(roleRules::add);   
	        role.add("rules", roleRules);
	        
	        rolesArray.add(role);
	    }); jsonFile.add("roles", rolesArray);

	   	rulesData.forEach((name, data) -> {
	   		JsonObject rule = new JsonObject();
	   		rule.addProperty("name", name);
	   		rule.addProperty("con", data.getCanOrNot());
	   		rule.addProperty("action", data.getAction());
	   		rule.addProperty("itemShowed", data.getItemShowed().getType().name());
	   		rule.addProperty("item", data.getItem().getType().name());
	        
	   		rulesArray.add(rule);
	   	});	jsonFile.add("rules", rulesArray);

	   	createPath();
	   	writeJson(jsonFile);
	}
	
	private void createPath() {
		File folder = path.getParent().toFile(); 
		
	    if (!folder.exists()) {
	    		folder.mkdirs();
	        try {
	        		folder.createNewFile();
	        		Files.writeString(path, "{}");
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }
	}
	
	private void writeJson(JsonElement jsonFile) {
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try {
			Files.writeString(path, gson.toJson(jsonFile));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void addPlayer(PlayerData playerData, String playerName) {
		playersData.put(playerName, playerData);
	}
	
	public void addRole(RoleData roleData, String roleName) {
		rolesData.put(roleName, roleData);
	}

	public void addRule(RuleData ruleData, String ruleName) {
		rulesData.put(ruleName, ruleData);
	}
	
	private ItemStack getItemFromName(String itemName) {
	    Material material = Material.matchMaterial(itemName);

	    if (material == null) return new ItemStack(Material.BARRIER);
	    return new ItemStack(material);
	}
	
	private ArrayList<String> toArrayList(JsonArray jsonArray) {
		ArrayList<String> list = new ArrayList<>();
		for (JsonElement element : jsonArray) list.add(element.getAsString());
		return list;
	}
	
	public void removeRole(String roleName) {
		rolesData.remove(roleName);
		for(Map.Entry<String, PlayerData> entry : playersData.entrySet()) 
		    entry.getValue().removeRole(roleName);
	}
	
	public void removeRule(String ruleName) {
		rulesData.remove(ruleName);
		for(Map.Entry<String, RoleData> entry : rolesData.entrySet()) 
		    entry.getValue().removeRule(ruleName);
	}
	
	public void removePlayer(String playerName) {
		playersData.remove(playerName);
	}
	
	public HashMap<String, PlayerData> getPlayers() {
		return playersData;
	}
	
	public HashMap<String, RoleData> getRoles() {
		return rolesData;
	}
	
	public HashMap<String, RuleData> getRules() {
		return rulesData;
	}
	
	public PlayerData getPlayer(String playerName) {
		return playersData.get(playerName);
	}
	
	public RoleData getRole(String roleName) {
		return rolesData.get(roleName);
	}
	
	public RuleData getRule(String ruleName) {
		return rulesData.get(ruleName);
	}
	
	public BddSync() {
		this.playersData = new HashMap<>();
		this.rolesData = new HashMap<>();
		this.rulesData = new HashMap<>();
		readJson();
	}
}
