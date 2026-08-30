package fr.civilisation.economy;

import org.bukkit.plugin.java.JavaPlugin;

public final class CivilisationEconomy extends JavaPlugin {
    private EconomyDatabase db;
    private EconomyApi api;

    @Override public void onEnable() {
        saveDefaultConfig();
        db=new EconomyDatabase(this); db.open(); db.migrate();
        api=new EconomyApi(this,db);
        EconomyCommand cmd=new EconomyCommand(this);
        getCommand("argent").setExecutor(cmd);
        getCommand("liquide").setExecutor(cmd);
        getCommand("economie").setExecutor(cmd);
        getCommand("eco").setExecutor(cmd);
        getLogger().info("CivilisationEconomy V4 prêt — données persistantes.");
    }

    @Override public void onDisable(){if(db!=null)db.close();}
    public EconomyApi api(){return api;}
}
