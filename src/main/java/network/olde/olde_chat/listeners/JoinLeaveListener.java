package network.olde.olde_chat.listeners;

import network.olde.olde_chat.OldeChat;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinLeaveListener implements Listener {

    @EventHandler
    public void onPlayerJoinEvent(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        String username = player.getDisplayName();

        if (player.hasPlayedBefore()) {
            event.setJoinMessage(ChatColor.translateAlternateColorCodes('&', "&l&a+ &r" + username));
        }
        else {
            event.setJoinMessage(ChatColor.translateAlternateColorCodes('&', "&l&a+ &r" + username));
            event.setJoinMessage(ChatColor.translateAlternateColorCodes('&', "Welcome to &eOldeMC&r, " + username + "!"));
        }
    }

    @EventHandler
    public void onLeaveEvent(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        String username = player.getDisplayName();

        event.setQuitMessage(ChatColor.translateAlternateColorCodes('&', "&l&c- &r" + username));
    }
}
