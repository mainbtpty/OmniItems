package com.onitechz.customitems;

import org.bukkit.Bukkit;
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
        if (this.getCommand("omniitem") != null) {
            this.getCommand("omniitem").setExecutor(this);
        }
        getLogger().info("OmniItems Core Engine Enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("OmniItems Core Engine Disabled.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Only in-game players can execute this command.");
            return true;
        }

        Player player = (Player) sender;

        if (command.getName().equalsIgnoreCase("omniitem")) {
            ItemStack customSword = new ItemStack(Material.DIAMOND_SWORD);
            ItemMeta meta = customSword.getItemMeta();

            if (meta != null) {
                meta.setDisplayName("Vanguard Greatsword");
                
                List<String> lore = new ArrayList<>();
                lore.add("An enterprise-tier custom textured asset.");
                lore.add("Right-Click to trigger abilities.");
                meta.setLore(lore);
                
                meta.setCustomModelData(10001);
                customSword.setItemMeta(meta);
            }

            player.getInventory().addItem(customSword);
            player.sendMessage("Successfully injected custom items framework asset.");
            return true;
        }

        return false;
    }
}
