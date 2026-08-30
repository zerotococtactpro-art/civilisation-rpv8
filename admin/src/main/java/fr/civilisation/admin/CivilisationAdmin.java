package fr.civilisation.admin;

import org.bukkit.plugin.java.JavaPlugin;

public final class CivilisationAdmin extends JavaPlugin {
    @Override
    public void onEnable() {
        saveDefaultConfig();
        AdminCommand command = new AdminCommand(this);
        getCommand("admin").setExecutor(command);
        getCommand("admin").setTabCompleter(command);
        getServer().getPluginManager().registerEvents(new AdminMenuListener(this), this);
        getLogger().info("CivilisationAdmin 3.1 prêt.");
    }
}
