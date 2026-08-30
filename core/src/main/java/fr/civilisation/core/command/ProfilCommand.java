package fr.civilisation.core.command;
import fr.civilisation.core.CivilisationCore; import org.bukkit.command.*; import org.bukkit.entity.Player;
public final class ProfilCommand implements CommandExecutor{
 private final CivilisationCore p; public ProfilCommand(CivilisationCore p){this.p=p;}
 public boolean onCommand(CommandSender s,Command c,String l,String[] a){if(!(s instanceof Player x))return true;
  x.sendMessage("§8§m------------------------------");x.sendMessage("§6§lPROFIL");x.sendMessage("§7Nom §f"+x.getName());x.sendMessage("§7UUID §f"+x.getUniqueId());x.sendMessage("§8§m------------------------------");return true;}
}
