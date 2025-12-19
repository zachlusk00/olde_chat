package network.olde.olde_chat;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import network.olde.olde_chat.commands.PrefixCommand;
import network.olde.olde_chat.commands.RankCommand;
import network.olde.olde_chat.handlers.AutoBroadcastHandler;
import network.olde.olde_chat.listeners.JoinLeaveListener;
import network.olde.olde_chat.listeners.PlayerChatListener;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.plugin.java.JavaPlugin;

public final class OldeChat extends JavaPlugin {

    @Override
    public void onEnable() {
        // APIS
        LuckPerms api = LuckPermsProvider.get();


        // Handlers
        AutoBroadcastHandler autoBroadcastHandler = new AutoBroadcastHandler(this);
        autoBroadcastHandler.startAutoBroadcast();

        // Listeners
        JoinLeaveListener joinLeaveListener = new JoinLeaveListener();
        getServer().getPluginManager().registerEvents(joinLeaveListener, this);
        PlayerChatListener playerChatListener = new PlayerChatListener();
        getServer().getPluginManager().registerEvents(playerChatListener, this);

        // Commands
        getCommand("rank").setExecutor(new RankCommand());
        getCommand("prefix").setExecutor(new PrefixCommand());

        // Start message
        Bukkit.getConsoleSender().sendMessage("[olde_chat] " + ChatColor.GREEN + "OldeChat Started.");

    }

    @Override
    public void onDisable() {
        // Stop message
        Bukkit.getConsoleSender().sendMessage("[olde_chat] " + ChatColor.RED + "OldeChat Stopped.");
    }
}
