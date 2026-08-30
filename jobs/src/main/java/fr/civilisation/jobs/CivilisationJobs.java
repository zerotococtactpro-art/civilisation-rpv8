package fr.civilisation.jobs;
import fr.civilisation.core.api.CivilisationApi;import fr.civilisation.economy.EconomyApi;import org.bukkit.plugin.java.JavaPlugin;
public final class CivilisationJobs extends JavaPlugin{
 private JobManager jobs;
 public void onEnable(){saveDefaultConfig();CivilisationApi c=getServer().getServicesManager().load(CivilisationApi.class);if(c==null){getServer().getPluginManager().disablePlugin(this);return;}EconomyApi e=((fr.civilisation.economy.CivilisationEconomy)getServer().getPluginManager().getPlugin("CivilisationEconomy")).api();jobs=new JobManager(this,e);var cmd=new JobCommand(this);getCommand("metiers").setExecutor(cmd);getCommand("metier").setExecutor(cmd);getServer().getPluginManager().registerEvents(new JobListener(this),this);}
 public JobManager jobs(){return jobs;}
}
