package fr.civilisation.banking;

import fr.civilisation.economy.EconomyApi;
import org.bukkit.plugin.java.JavaPlugin;

public final class CivilisationBanking extends JavaPlugin {
    private BankingManager manager;
    private EconomyApi economy;

    @Override public void onEnable() {
        saveDefaultConfig();
        var economyPlugin=getServer().getPluginManager().getPlugin("CivilisationEconomy");
        if(economyPlugin==null){getServer().getPluginManager().disablePlugin(this);return;}
        economy=((fr.civilisation.economy.CivilisationEconomy)economyPlugin).api();
        manager=new BankingManager();
        BankCommand cmd=new BankCommand(this);
        getCommand("banque").setExecutor(cmd);
        getCommand("banque").setTabCompleter(cmd);
        getServer().getPluginManager().registerEvents(new BankListener(this),this);
        getLogger().info("CivilisationBanking V4 prêt.");
    }
    public BankingManager manager(){return manager;}
    public EconomyApi economy(){return economy;}
}
