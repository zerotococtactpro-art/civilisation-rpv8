package fr.civilisation.jobs;

import org.bukkit.command.*;
import org.bukkit.entity.Player;
import java.util.*;

public final class JobCommand implements CommandExecutor, TabCompleter {
    private final CivilisationJobs p;
    public JobCommand(CivilisationJobs p){this.p=p;}

    public boolean onCommand(CommandSender s, Command c, String l, String[] a){
        if(!(s instanceof Player x)) return true;
        if(a.length==0 || a[0].equalsIgnoreCase("liste") || l.equalsIgnoreCase("metiers")){
            list(x); return true;
        }
        switch(a[0].toLowerCase(Locale.ROOT)){
            case "postuler","choisir" -> {
                if(a.length<2){x.sendMessage("§c/metier postuler <id>");return true;}
                if(p.getConfig().getBoolean("application.require-approval",true)){
                    if(p.jobs().apply(x.getUniqueId(),a[1])) x.sendMessage("§aCandidature envoyée. §7Un membre du staff doit l'accepter.");
                    else x.sendMessage("§cMétier inconnu.");
                } else if(p.jobs().choose(x.getUniqueId(),a[1])) x.sendMessage("§aMétier choisi : §f"+p.jobs().current(x.getUniqueId()).name());
                else x.sendMessage("§cMétier inconnu.");
            }
            case "demande" -> {
                String app=p.jobs().application(x.getUniqueId());
                x.sendMessage(app==null?"§7Aucune candidature en attente.":"§eCandidature : §f"+app);
            }
            case "info" -> {
                var j=p.jobs().current(x.getUniqueId());
                x.sendMessage("§8§m--------------------------------");
                x.sendMessage("§6§lMON MÉTIER");
                x.sendMessage("§7Métier : §f"+(j==null?"Aucun":j.name()));
                x.sendMessage("§7Niveau : §e"+p.jobs().level(x.getUniqueId()));
                x.sendMessage("§7XP : §b"+p.jobs().xp(x.getUniqueId()));
                String app=p.jobs().application(x.getUniqueId());
                if(app!=null)x.sendMessage("§7Candidature : §e"+app+" §7(en attente)");
                x.sendMessage("§8§m--------------------------------");
            }
            case "quitter" -> {p.jobs().leave(x.getUniqueId());x.sendMessage("§eMétier quitté.");}
            case "accepter" -> {
                if(!x.hasPermission("civilisation.jobs.admin")){x.sendMessage("§cPermission staff requise.");return true;}
                if(a.length<2){x.sendMessage("§c/metier accepter <joueur>");return true;}
                Player t=p.getServer().getPlayerExact(a[1]);
                if(t!=null && p.jobs().approve(t.getUniqueId())) x.sendMessage("§aCandidature acceptée pour §f"+t.getName());
                else x.sendMessage("§cCandidature introuvable.");
            }
            case "refuser" -> {
                if(!x.hasPermission("civilisation.jobs.admin")){x.sendMessage("§cPermission staff requise.");return true;}
                if(a.length<2){x.sendMessage("§c/metier refuser <joueur>");return true;}
                Player t=p.getServer().getPlayerExact(a[1]);
                if(t!=null && p.jobs().deny(t.getUniqueId())) x.sendMessage("§eCandidature refusée.");
                else x.sendMessage("§cCandidature introuvable.");
            }
            default -> list(x);
        }
        return true;
    }

    private void list(Player x){
        x.sendMessage("§8§m--------------------------------");
        x.sendMessage("§6§lMÉTIERS CIVILISATION");
        for(var j:p.jobs().all()) x.sendMessage("§e"+j.id()+" §7» §f"+j.name()+" §8| §a"+j.salary()+" CR/h");
        x.sendMessage("§7Postuler : §e/metier postuler <id>");
        x.sendMessage("§7Infos : §e/metier info");
        x.sendMessage("§8§m--------------------------------");
    }

    public List<String> onTabComplete(CommandSender s,Command c,String l,String[] a){
        if(a.length==1)return List.of("liste","postuler","demande","info","quitter","accepter","refuser");
        if(a.length==2&&a[0].equalsIgnoreCase("postuler"))return p.jobs().all().stream().map(x->x.id()).toList();
        if(a.length==2&&(a[0].equalsIgnoreCase("accepter")||a[0].equalsIgnoreCase("refuser")))
            return p.getServer().getOnlinePlayers().stream().map(Player::getName).toList();
        return List.of();
    }
}
