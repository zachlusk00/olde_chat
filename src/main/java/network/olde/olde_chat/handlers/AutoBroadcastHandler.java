package network.olde.olde_chat.handlers;

import network.olde.olde_chat.OldeChat;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class AutoBroadcastHandler {
    private final OldeChat plugin;
    private final File file;
    private FileConfiguration config;
    private List<String> messages;
    private int accumulator = 0;

    public AutoBroadcastHandler(OldeChat plugin) {
        this.plugin = plugin;

        plugin.getDataFolder().mkdirs();
        this.file = new File(plugin.getDataFolder(), "autobroadcast.yml");

        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    Bukkit.getConsoleSender().sendMessage("Error: autobroadcast.yml has already exists");
                }
            } catch (IOException e) {
                Bukkit.getConsoleSender().sendMessage(ChatColor.RED + "Error: autobroadcast.yml has could not be created");
            }
        }

        this.config = YamlConfiguration.loadConfiguration(file);

        if (!config.contains("messages")) {
            populateDefaultMessages();
        }
        else {
            loadMessages();
        }
    }

    public void startAutoBroadcast() {
        new BukkitRunnable() {
            @Override
            public void run() {
                for (Player p : Bukkit.getServer().getOnlinePlayers()) {
                    p.sendMessage(ChatColor.translateAlternateColorCodes('&', messages.get(accumulator)));
                }
                accumulator++;

                if (accumulator >= messages.size()) accumulator = 0;
            }
        }.runTaskTimer(plugin, 0L, 12000L);
    }

    private void loadMessages() {
        messages = config.getStringList("messages");
    }

    private void populateDefaultMessages () {
        String[] defaultMessages = {
                "&7[&6AutoBroadcast&7] &bEdit messages in autobroadcast.yml",
                "&7[&6AutoBroadcast&7] &cThis is an autobroadcast message",
                "&7[&6AutoBroadcast&7] &dMade by Luminyl"
        };
        config.set("messages", Arrays.asList(defaultMessages));
        try {
            config.save(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        loadMessages();
    }
}
