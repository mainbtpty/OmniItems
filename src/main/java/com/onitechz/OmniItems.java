package com.onitechz.customitems;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.ArrayList;
import java.util.List;

public final class OmniItems extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        // Register the administration command execution routing thread
        if (this.getCommand("omniitem") != null) {
            this.getCommand("omniitem").setExecutor(this);
        }
        
        getLogger().info("========================================");
        getLogger().info("OmniItems Core Engine Enabled Successfully");
        getLogger().info("========================================");
    }

    @Override
    public void onDisable() {
        getLogger().info("OmniItems Core Engine Shut Down Safely");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        // Safeguard to ensure only players can receive the custom items interface
        if (!(sender instanceof Player)) {
            sender.sendMessage(ChatColor.RED + "Only in-game players can execute this security command.");
            return true;
        }

        Player player = (Player) sender;

        if (command.getName().equalsIgnoreCase("omniitem")) {
            // Base custom item framework structure configuration
            ItemStack customSword = new ItemStack(Material.DIAMOND_SWORD);
            ItemMeta meta = customSword.getItemMeta();

            if (meta != null) {
                // Formatting with clean visual parameters for premium assets
                meta.setDisplayName(ChatColor.GOLD + "" + ChatColor.BOLD + "⚡ Vanguard Greatsword ⚡");
                
                List<String> lore = new ArrayList<>();
                lore.add(ChatColor.GRAY + "An enterprise-tier custom textured asset.");
                lore.add("");
                lore.add(ChatColor.YELLOW + "» Right-Click to trigger abilities.");
                meta.setLore(lore);
                
                // Set custom model data - this maps directly to resource pack textures
                meta.setCustomModelData(10001);
                customSword.setItemMeta(meta);
            }

            // Securely deliver the generated custom container item to the client
            player.getInventory().addItem(customSword);
            player.sendMessage(ChatColor.GREEN + "» Successfully injected custom textured item framework asset into your inventory container.");
            return true;
        }

        return false;
    }
}
