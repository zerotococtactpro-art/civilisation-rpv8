package fr.civilisation.security;
import org.bukkit.plugin.java.JavaPlugin;
public final class CivilisationSecurity extends JavaPlugin{
 public void onEnable(){saveDefaultConfig();getCommand("securite").setExecutor(new SecurityCommand(this));getLogger().info("CivilisationSecurity prêt.");}
}
