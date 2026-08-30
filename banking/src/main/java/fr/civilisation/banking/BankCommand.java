package fr.civilisation.banking;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.*;
import org.bukkit.entity.Player;
import java.util.*;

public final class BankCommand implements CommandExecutor, TabCompleter {
    private final CivilisationBanking p;
    private final Map<UUID,Location> pos1=new HashMap<>();
    private final Map<UUID,Location> pos2=new HashMap<>();

    public BankCommand(CivilisationBanking p){this.p=p;}

    public boolean onCommand(CommandSender s,Command c,String l,String[] a){
        if(!(s instanceof Player x))return true;

        if(a.length>0&&a[0].equalsIgnoreCase("admin")){
            if(!x.hasPermission("civilisation.banking.admin")){x.sendMessage("§cPermission admin banque requise.");return true;}
            if(a.length>=2){
                switch(a[1].toLowerCase(Locale.ROOT)){
                    case "pos1" -> {pos1.put(x.getUniqueId(),x.getLocation());x.sendMessage("§aPosition 1 enregistrée.");return true;}
                    case "pos2" -> {pos2.put(x.getUniqueId(),x.getLocation());x.sendMessage("§aPosition 2 enregistrée.");return true;}
                    case "creer" -> {
                        if(a.length<3){x.sendMessage("§c/banque admin creer <nom>");return true;}
                        Location A=pos1.get(x.getUniqueId()),B=pos2.get(x.getUniqueId());
                        if(A==null||B==null){x.sendMessage("§cFais d'abord pos1 et pos2.");return true;}
                        p.manager().create(a[2],A,B);x.sendMessage("§aAgence §f"+a[2]+" §acréée.");
                        return true;
                    }
                    case "supprimer" -> {if(a.length<3){x.sendMessage("§c/banque admin supprimer <nom>");return true;}p.manager().remove(a[2]);x.sendMessage("§eAgence supprimée.");return true;}
                    case "liste" -> {x.sendMessage("§6Agences :");p.manager().zones().forEach(z->x.sendMessage("§e• "+z.name()));return true;}
                }
            }
            x.sendMessage("§6/banque admin pos1");
            x.sendMessage("§6/banque admin pos2");
            x.sendMessage("§6/banque admin creer <nom>");
            x.sendMessage("§6/banque admin supprimer <nom>");
            x.sendMessage("§6/banque admin liste");
            return true;
        }

        if(p.getConfig().getBoolean("zone-required",true)&&!p.manager().inside(x.getLocation())){
            x.sendMessage("§c🏦 Vous devez être dans une agence bancaire.");
            return true;
        }
        new BankMenu(p).open(x);
        return true;
    }

    public List<String> onTabComplete(CommandSender s,Command c,String l,String[] a){
        if(a.length==1)return List.of("admin");
        if(a.length==2)return List.of("pos1","pos2","creer","supprimer","liste");
        return List.of();
    }
}
