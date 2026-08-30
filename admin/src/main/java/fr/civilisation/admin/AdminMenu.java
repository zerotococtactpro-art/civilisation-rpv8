package fr.civilisation.admin;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;

public final class AdminMenu {
    private final CivilisationAdmin plugin;
    public AdminMenu(CivilisationAdmin plugin){this.plugin=plugin;}

    public static final String TITLE = "§4§l⚙ ADMINISTRATION";

    public void open(Player p) {
        Inventory inv=Bukkit.createInventory(new Holder("main"),45,TITLE);
        item(inv,10,Material.COMMAND_BLOCK,"§c⚙ Administration", "§7Outils généraux");
        item(inv,12,Material.GOLD_BLOCK,"§6💰 Économie", "§7Voir / gérer l'économie");
        item(inv,14,Material.IRON_PICKAXE,"§e👷 Métiers", "§7Gérer les candidatures");
        item(inv,16,Material.PAPER,"§b🏠 Propriété", "§7Gestion des parcelles");
        item(inv,28,Material.SPYGLASS,"§9📹 Sécurité", "§7Systèmes de sécurité");
        item(inv,30,Material.PLAYER_HEAD,"§a👥 Joueurs", "§7Outils de modération");
        item(inv,32,Material.BOOK,"§d📜 Logs", "§7Journal d'administration");
        item(inv,34,Material.REDSTONE_TORCH,"§c🚨 Staff", "§7Outils staff");
        item(inv,40,Material.BARRIER,"§cFermer", "§7Fermer le menu");
        p.openInventory(inv);
    }

    public void openGeneral(Player p) {
        Inventory inv=Bukkit.createInventory(new Holder("general"),27,"§4§l⚙ ADMIN");
        item(inv,11,Material.ENDER_PEARL,"§bTéléportation","§7Utilisez §f/admin tp <joueur>");
        item(inv,13,Material.CHEST,"§eInventaire joueur","§7Utilisez §f/admin invsee <joueur>");
        item(inv,15,Material.ICE,"§cFreeze","§7Utilisez §f/admin freeze <joueur>");
        item(inv,22,Material.ARROW,"§7Retour","§7Menu principal");
        p.openInventory(inv);
    }

    public void openJobs(Player p) {
        Inventory inv=Bukkit.createInventory(new Holder("jobs"),27,"§4§l👷 MÉTIERS STAFF");
        item(inv,11,Material.WRITABLE_BOOK,"§eCandidatures","§7Voir les candidatures via §f/metier demande");
        item(inv,13,Material.EMERALD,"§aAccepter","§7§f/metier accepter <joueur>");
        item(inv,15,Material.BARRIER,"§cRefuser","§7§f/metier refuser <joueur>");
        item(inv,22,Material.ARROW,"§7Retour","§7Menu principal");
        p.openInventory(inv);
    }

    public void openPlayers(Player p) {
        Inventory inv=Bukkit.createInventory(new Holder("players"),27,"§4§l👥 JOUEURS");
        item(inv,11,Material.PLAYER_HEAD,"§aInvsee","§7§f/admin invsee <joueur>");
        item(inv,13,Material.ICE,"§cFreeze","§7§f/admin freeze <joueur>");
        item(inv,15,Material.ENDER_PEARL,"§bTP","§7§f/admin tp <joueur>");
        item(inv,22,Material.ARROW,"§7Retour","§7Menu principal");
        p.openInventory(inv);
    }

    public void openLogs(Player p) {
        Inventory inv=Bukkit.createInventory(new Holder("logs"),27,"§4§l📜 LOGS");
        item(inv,13,Material.BOOK,"§dLogs","§7Les logs détaillés seront reliés au système d'audit.");
        item(inv,22,Material.ARROW,"§7Retour","§7Menu principal");
        p.openInventory(inv);
    }

    public void openComing(Player p, String title, Material material, String description) {
        Inventory inv=Bukkit.createInventory(new Holder("coming"),27,title);
        item(inv,13,material,title.replace("§4§l",""),description);
        item(inv,22,Material.ARROW,"§7Retour","§7Menu principal");
        p.openInventory(inv);
    }

    private void item(Inventory i,int slot,Material m,String name,String lore){
        ItemStack x=new ItemStack(m);
        ItemMeta meta=x.getItemMeta();
        meta.setDisplayName(name);
        meta.setLore(List.of(lore,"§8Cliquez pour ouvrir"));
        x.setItemMeta(meta);
        i.setItem(slot,x);
    }

    public static final class Holder implements InventoryHolder {
        private final String page;
        public Holder(String page){this.page=page;}
        public String page(){return page;}
        @Override public Inventory getInventory(){return null;}
    }
}
