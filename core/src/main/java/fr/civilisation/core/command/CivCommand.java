package fr.civilisation.core.command;
import fr.civilisation.core.CivilisationCore; import org.bukkit.command.*;
public final class CivCommand implements CommandExecutor{
 private final CivilisationCore p; public CivCommand(CivilisationCore p){this.p=p;}
 public boolean onCommand(CommandSender s,Command c,String l,String[] a){
  if(a.length==1&&a[0].equalsIgnoreCase("reload")&&s.hasPermission("civilisation.admin")){p.reloadConfig();s.sendMessage("§aCivilisation rechargé.");return true;}
  s.sendMessage("§6/civ reload"); return true;
 }}
