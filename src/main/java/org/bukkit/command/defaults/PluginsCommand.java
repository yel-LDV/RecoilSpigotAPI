package org.bukkit.command.defaults;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

public class PluginsCommand extends BukkitCommand {
    public PluginsCommand(String name) {
        super(name);
        this.description = "Gets a list of plugins running on the server";
        this.usageMessage = "/plugins";
        this.setPermission("bukkit.command.plugins");
        this.setAliases(Arrays.asList("pl"));
    }

    @Override
    public boolean execute(CommandSender sender, String currentAlias, String[] args) {
        if (!testPermission(sender)) return true;

        sender.sendMessage("Plugins " + getPluginList());
        return true;
    }

    private String getPluginList() {
        if (detailedPluginList()) return getDetailedPluginList(); // RecoilSpigot - Detailed plugin list
        StringBuilder pluginList = new StringBuilder();
        Plugin[] plugins = Bukkit.getPluginManager().getPlugins();

        for (Plugin plugin : plugins) {
            if (pluginList.length() > 0) {
                pluginList.append(ChatColor.WHITE);
                pluginList.append(", ");
            }

            pluginList.append(plugin.isEnabled() ? ChatColor.GREEN : ChatColor.RED);
            pluginList.append(plugin.getDescription().getName());
        }

        return "(" + plugins.length + "): " + pluginList.toString();
    }

    // RecoilSpigot start - Detailed plugin list
    private static boolean detailedPluginList() {
        com.recoilspigot.settings.SettingsManager settings = com.recoilspigot.RecoilSpigot.getSettingsManager();
        return settings != null && settings.contains("commands.detailedPluginList") && settings.getBoolean("commands.detailedPluginList");
    }

    private static final class Entry {
        final String name;
        final String version;
        final boolean enabled;

        Entry(org.bukkit.plugin.PluginDescriptionFile description, boolean enabled) {
            this.name = description.getName();
            this.version = description.getVersion();
            this.enabled = enabled;
        }
    }

    /**
     * "Name (v1.0.0)" for every plugin: the name in aqua, or in red when the plugin is disabled or couldn't be loaded,
     * and the version in gray, sorted by name.
     */
    private String getDetailedPluginList() {
        java.util.List<Entry> entries = new java.util.ArrayList<Entry>();
        for (Plugin plugin : Bukkit.getPluginManager().getPlugins()) {
            entries.add(new Entry(plugin.getDescription(), plugin.isEnabled()));
        }
        if (Bukkit.getPluginManager() instanceof org.bukkit.plugin.SimplePluginManager) {
            for (org.bukkit.plugin.PluginDescriptionFile failed : ((org.bukkit.plugin.SimplePluginManager) Bukkit.getPluginManager()).getFailedPlugins()) {
                entries.add(new Entry(failed, false));
            }
        }
        java.util.Collections.sort(entries, new java.util.Comparator<Entry>() {
            @Override
            public int compare(Entry a, Entry b) {
                return String.CASE_INSENSITIVE_ORDER.compare(a.name, b.name);
            }
        });

        StringBuilder pluginList = new StringBuilder();
        for (Entry entry : entries) {
            if (pluginList.length() > 0) {
                pluginList.append(ChatColor.WHITE).append(", ");
            }
            pluginList.append(entry.enabled ? ChatColor.AQUA : ChatColor.RED).append(entry.name);
            String version = entry.version;
            if (version != null && !version.isEmpty()) {
                boolean prefixed = version.length() > 1 && (version.charAt(0) == 'v' || version.charAt(0) == 'V') && Character.isDigit(version.charAt(1));
                pluginList.append(ChatColor.GRAY).append(" (").append(prefixed ? "" : "v").append(version).append(")");
            }
        }

        return "(" + entries.size() + "): " + pluginList.toString();
    }
    // RecoilSpigot end

    // Spigot Start
    @Override
    public java.util.List<String> tabComplete(CommandSender sender, String alias, String[] args) throws IllegalArgumentException
    {
        return java.util.Collections.emptyList();
    }
    // Spigot End
}
