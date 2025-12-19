package network.olde.olde_chat.listeners;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class PlayerChatListener implements Listener {
    @EventHandler
    public void onPlayerChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        String username = player.getDisplayName();
        String message = event.getMessage();

        // LuckPerms Information
        LuckPerms luckPerms = LuckPermsProvider.get();
        User user = luckPerms.getPlayerAdapter(Player.class).getUser(player);
        String prefix = user.getCachedData().getMetaData().getPrefix();

        // Todo: Create config that allows setting chat color and prefix, might need to be custom because of luckperms

        if (prefix != null) {
            event.setFormat(ChatColor.translateAlternateColorCodes('&', prefix + username + " &r» " + message));
            return;
        }

        event.setFormat(ChatColor.translateAlternateColorCodes('&', username + " &r» " + message));

    }
}
