package fr.civilisation.core;
import fr.civilisation.core.api.CivilisationApi;
import fr.civilisation.core.data.Database;
import fr.civilisation.core.command.*;
import fr.civilisation.core.listener.JoinListener;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;

public final class CivilisationCore extends JavaPlugin {
  private Database db;
  private CivilisationApi api;
  @Override public void onEnable() {
    saveDefaultConfig();
    db=new Database(this); db.open(); db.migrate();
    api=new CivilisationApi(db);
    getServer().getServicesManager().register(CivilisationApi.class,api,this,ServicePriority.Normal);
    getCommand("civ").setExecutor(new CivCommand(this));
    getCommand("profil").setExecutor(new ProfilCommand(this));
    getServer().getPluginManager().registerEvents(new JoinListener(this),this);
    getLogger().info("CivilisationCore 3.0 prêt.");
  }
  @Override public void onDisable(){ if(db!=null) db.close(); }
  public Database db(){return db;} public CivilisationApi api(){return api;}
}
