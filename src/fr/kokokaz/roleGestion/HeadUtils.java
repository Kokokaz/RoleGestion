package fr.kokokaz.roleGestion;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;
import org.bukkit.profile.PlayerTextures;
import java.net.URL;
import java.util.Base64;
import java.util.UUID;
import java.util.Arrays;

public class HeadUtils {
	
	public static class HeadTextures {
		public static final String RETURN = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTMzYWQ1YzIyZGIxNjQzNWRhYWQ2MTU5MGFiYTUxZDkzNzkxNDJkZDU1NmQ2YzQyMmE3MTEwY2EzYWJlYTUwIn19fQ==";
		public static final String LEFT_ARROW = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzZlYmFhNDFkMWQ0MDVlYjZiNjA4NDViYjlhYzcyNGFmNzBlODVlYWM4YTk2YTU1NDRiOWUyM2FkNmM5NmM2MiJ9fX0=";
		public static final String RIGHT_ARROW = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODM5OWU1ZGE4MmVmNzc2NWZkNWU0NzJmMzE0N2VkMTE4ZDk4MTg4NzczMGVhN2JiODBkN2ExYmVkOThkNWJhIn19fQ==";
		public static final String CROSS = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmViNTg4YjIxYTZmOThhZDFmZjRlMDg1YzU1MmRjYjA1MGVmYzljYWI0MjdmNDYwNDhmMThmYzgwMzQ3NWY3In19fQ==";
		public static final String NAME = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZjY3OWY0OGNkNDExZmViMTVjMjgwYjVkMTVkOWQ2NjBmM2ZjMDA0NWJkMmE4NmQ4NGJkNDU1YWJiYmRlYjY1MyJ9fX0=";
		public static final String PLUS = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDM2MmFjNmQ5ZmY4YmZiYzliYWRhYzM1ZjYyN2NiZTkxN2FjMjVhZjhlNmU5ZDM4MmNlM2RkMzE3YWMwMzk4In19fQ==";
		public static final String SPACE = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTEwNTY2NDdhMDE5MjY4N2U3YTA4Y2Q2NWQ5ZWNlM2UzZDAyYzY3MTExYWY1MGJhYmQ5YjZjOTU1Y2ViNjEwYSJ9fX0=";
		public static final String CHECK = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZWVmZDRjZmE5MTQzMzk4ZTExZWJjZTNmYjJlY2JiZjU2YTA3M2UzNTYzZjZlZjZhY2FlNGNiNzM5N2U1ODhiMiJ9fX0=";
		public static final String SWITCH_OFF = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTc1OGU5MzcxYzRlNjEyNWFjYWY1YmZlNWU4ZTMxYTU2Zjk3OTYxMDBlOTA1NjkxNzgyZTI4MzZhNGMwNTNhIn19fQ==";
		public static final String SWITCH_ON = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYmVlOGU1YWQ2ZDM1OTFjOWU2ZDUwZTlmNWRhZDFhYTJiZDA0NGFkMTQ2OWMxOGYyNjFiZjBkYzExMWY1NGNlMiJ9fX0=";
	}
	
	public static ItemStack getPlayerHead(String playerName, String displayName, String... lore) {
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) head.getItemMeta();

        if (meta != null) {
            @SuppressWarnings("deprecation")
			OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(playerName);
            meta.setOwningPlayer(offlinePlayer);
            meta.setDisplayName(displayName);
            
            if (lore.length > 0) meta.setLore(Arrays.asList(lore));

            head.setItemMeta(meta);
        }       
        return head;
    }

    @SuppressWarnings("deprecation")
	public static ItemStack createCustomHead(String base64, String name, String... lore) {
        ItemStack head = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) head.getItemMeta();
        PlayerProfile profile = Bukkit.createPlayerProfile(UUID.randomUUID());
        PlayerTextures textures = profile.getTextures();

        try {
            String decoded = new String(Base64.getDecoder().decode(base64));
            String urlString = decoded.substring(decoded.indexOf("url\":\"") + 6, decoded.lastIndexOf("\""));
            
            textures.setSkin(new URL(urlString));
            profile.setTextures(textures);
            meta.setOwnerProfile(profile);
        } catch (Exception e) { e.printStackTrace(); }

        meta.setDisplayName(name);
        if (lore.length > 0)
            meta.setLore(Arrays.asList(lore));

        head.setItemMeta(meta);
        return head;
    }
}