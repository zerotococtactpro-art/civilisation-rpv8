package fr.civilisation.property;
import fr.civilisation.core.api.CivilisationApi;import fr.civilisation.economy.EconomyApi;import org.bukkit.plugin.java.JavaPlugin;
public final class CivilisationProperty extends JavaPlugin{
 private PropertyManager m;
 public void onEnable(){saveDefaultConfig();if(getServer().getPluginManager().getPlugin("CivilisationEconomy")==null){getServer().getPluginManager().disablePlugin(this);return;}EconomyApi e=((fr.civilisation.economy.CivilisationEconomy)getServer().getPluginManager().getPlugin("CivilisationEconomy")).api();m=new PropertyManager(this,e);getCommand("parcelle").setExecutor(new PropertyCommand(this));getServer().getPluginManager().registerEvents(new PropertyListener(this),this);}
 public PropertyManager manager(){return m;}
}
