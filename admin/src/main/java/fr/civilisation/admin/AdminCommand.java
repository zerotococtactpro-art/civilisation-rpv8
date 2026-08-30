package fr.civilisation.admin;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.command.*;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.Locale;

public final class AdminCommand implements CommandExecutor, TabCompleter {
    private final CivilisationAdmin plugin;

    public AdminCommand(CivilisationAdmin plugin) { this.plugin = plugin; }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] a) {
        if (!sender.hasPermission("civilisation.admin.staff")) {
            sender.sendMessage("§cAccès refusé.");
            return true;
        }

        if (a.length == 0) {
            help(sender);
            return true;
        }

        switch (a[0].toLowerCase(Locale.ROOT)) {
            case "menu" -> {
                if (sender instanceof Player p) new AdminMenu(plugin).open(p);
                else sender.sendMessage("§cCommande joueur uniquement.");
            }
            case "tp" -> teleport(sender, a);
            case "invsee" -> invsee(sender, a);
            case "freeze" -> freeze(sender, a);
            case "unfreeze" -> unfreeze(sender, a);
            case "vanish" -> sender.sendMessage("§eVanish : réservé aux outils staff avancés.");
            case "reload" -> {
                if (!sender.hasPermission("civilisation.admin.super")) {
                    sender.sendMessage("§cPermission super-admin requise.");
                    return true;
                }
                plugin.reloadConfig();
                sender.sendMessage("§aConfiguration admin rechargée.");
            }
            case "jobs" -> sender.sendMessage("§6Jobs : §7les validations et restrictions sont gérées par CivilisationJobs.");
            case "logs" -> sender.sendMessage("§6Logs : §7l'audit Core doit être utilisé pour tracer les actions.");
            default -> help(sender);
        }
        return true;
    }

    private void teleport(CommandSender s, String[] a) {
        if (!(s instanceof Player p)) return;
        if (a.length < 2) { s.sendMessage("§c/admin tp <joueur>"); return; }
        Player target=Bukkit.getPlayerExact(a[1]);
        if(target==null){s.sendMessage("§cJoueur introuvable.");return;}
        p.teleport(target.getLocation());
        s.sendMessage("§aTéléporté vers §f"+target.getName()+"§a.");
    }

    private void invsee(CommandSender s, String[] a) {
        if (!(s instanceof Player p)) return;
        if (a.length < 2) { s.sendMessage("§c/admin invsee <joueur>"); return; }
        Player target=Bukkit.getPlayerExact(a[1]);
        if(target==null){s.sendMessage("§cJoueur introuvable.");return;}
        p.openInventory(target.getInventory());
    }

    private void freeze(CommandSender s, String[] a) {
        if (a.length < 2) { s.sendMessage("§c/admin freeze <joueur>"); return; }
        Player target=Bukkit.getPlayerExact(a[1]);
        if(target==null){s.sendMessage("§cJoueur introuvable.");return;}
        target.setWalkSpeed(0f);
        target.sendMessage("§cVous êtes temporairement immobilisé par le staff.");
        s.sendMessage("§a"+target.getName()+" immobilisé.");
    }

    private void unfreeze(CommandSender s, String[] a) {
        if (a.length < 2) { s.sendMessage("§c/admin unfreeze <joueur>"); return; }
        Player target=Bukkit.getPlayerExact(a[1]);
        if(target==null){s.sendMessage("§cJoueur introuvable.");return;}
        target.setWalkSpeed(0.2f);
        target.sendMessage("§aVous pouvez à nouveau vous déplacer.");
        s.sendMessage("§a"+target.getName()+" débloqué.");
    }

    private void help(CommandSender s) {
        s.sendMessage("§8§m--------------------------------");
        s.sendMessage("§c§lCIVILISATION ADMIN");
        s.sendMessage("§e/admin menu §7- panneau staff");
        s.sendMessage("§e/admin tp <joueur>");
        s.sendMessage("§e/admin invsee <joueur>");
        s.sendMessage("§e/admin freeze <joueur>");
        s.sendMessage("§e/admin unfreeze <joueur>");
        s.sendMessage("§e/admin vanish");
        s.sendMessage("§e/admin jobs");
        s.sendMessage("§e/admin logs");
        s.sendMessage("§e/admin reload §8(super-admin)");
        s.sendMessage("§8§m--------------------------------");
    }

    @Override
    public List<String> onTabComplete(CommandSender s, Command c, String l, String[] a) {
        if(a.length==1) return List.of("menu","tp","invsee","freeze","unfreeze","vanish","jobs","logs","reload");
        if(a.length==2 && List.of("tp","invsee","freeze").contains(a[0].toLowerCase()))
            return Bukkit.getOnlinePlayers().stream().map(Player::getName).toList();
        return List.of();
    }
}
