package fr.civilisation.property;
import org.bukkit.command.*;import org.bukkit.entity.Player;
public final class PropertyCommand implements CommandExecutor{
 private final CivilisationProperty p;public PropertyCommand(CivilisationProperty p){this.p=p;}
 public boolean onCommand(CommandSender s,Command c,String l,String[] a){if(!(s instanceof Player x))return true;var q=p.manager().at(x.getLocation());if(a.length==0||a[0].equalsIgnoreCase("info")){x.sendMessage(q==null?"§aZone libre — 64x64 blocs.":"§6Parcelle §f"+(q.owner().equals(x.getUniqueId())?"à vous":"propriétaire"));return true;}if(a[0].equalsIgnoreCase("acheter")){if(p.manager().buy(x))x.sendMessage("§a🏠 Parcelle achetée !");else x.sendMessage("§cAchat impossible (solde ou parcelle occupée).");}return true;}
}
