package me.koorosh.geyserfix;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.event.Listener;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import org.geysermc.floodgate.api.FloodgateApi;

public class Main extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        Bukkit.getPluginManager().registerEvents(this, this);

        getLogger().info("KooroshGeyserFix 3.0 Loaded");
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {

        Player player = event.getPlayer();

        boolean bedrock = false;

        try {
            bedrock = FloodgateApi.getInstance()
                    .isFloodgatePlayer(player.getUniqueId());
        } catch (Exception ignored) {
        }

        if (bedrock) {

            for (String message :
                    getConfig().getStringList("bedrock-message")) {

                player.sendMessage(message);
            }

        } else {

            for (String message :
                    getConfig().getStringList("java-message")) {

                player.sendMessage(message);
            }
        }
    }

    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args) {

        if (command.getName().equalsIgnoreCase("geyserfix")) {

            sender.sendMessage("§6KooroshGeyserFix 3.0");

            sender.sendMessage(
                    "§aGeyser: " +
                    (Bukkit.getPluginManager()
                            .getPlugin("Geyser-Spigot") != null)
            );

            sender.sendMessage(
                    "§aFloodgate: " +
                    (Bukkit.getPluginManager()
                            .getPlugin("floodgate") != null)
            );

            return true;
        }

        return false;
    }
}
