package net.untold.opguard;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Locale;

public final class OpGuard extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("UnToldOpGuard enabled: /op is console-only for player chat commands.");
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        String message = event.getMessage();
        if (message == null || message.length() < 2 || message.charAt(0) != '/') return;

        String commandLine = message.substring(1).trim();
        if (commandLine.isEmpty()) return;

        String label = commandLine.split("\\s+", 2)[0].toLowerCase(Locale.ROOT);
        // Block /op and namespaced forms such as /minecraft:op or /bukkit:op.
        int namespaceSeparator = label.lastIndexOf(':');
        String rootCommand = namespaceSeparator >= 0
                ? label.substring(namespaceSeparator + 1)
                : label;

        if (rootCommand.equals("op")) {
            event.setCancelled(true);
            event.getPlayer().sendMessage(ChatColor.RED + "Only the server console can use /op.");
            getLogger().warning("Blocked in-game /op attempt by " + event.getPlayer().getName()
                    + ": " + message);
        }
    }
}
