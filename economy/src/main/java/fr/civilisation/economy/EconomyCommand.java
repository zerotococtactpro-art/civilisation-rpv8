package fr.civilisation.economy;
import org.bukkit.command.*;import org.bukkit.entity.Player;
public final class EconomyCommand implements CommandExecutor{
 private final CivilisationEconomy p;public EconomyCommand(CivilisationEconomy p){this.p=p;}
 public boolean onCommand(CommandSender s,Command c,String l,String[] a){if(!(s instanceof Player x))return true;double li=p.api().liquid(x.getUniqueId()),ba=p.api().bank(x.getUniqueId());
  x.sendMessage("§8§m--------------------------------");x.sendMessage("§6§lCOMPTE");x.sendMessage("§7Liquide : §a"+f(li)+" CR");x.sendMessage("§7Banque : §b"+f(ba)+" CR");x.sendMessage("§7Total : §e"+f(li+ba)+" CR");x.sendMessage("§8§m--------------------------------");return true;}
 private String f(double n){return String.format(java.util.Locale.US,"%,.2f",n);}
}
