package fr.civilisation.admin;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.inventory.InventoryClickEvent;

public final class AdminMenuListener implements Listener {
    private final CivilisationAdmin plugin;

    public AdminMenuListener(CivilisationAdmin plugin){this.plugin=plugin;}

    @EventHandler
    public void click(InventoryClickEvent e) {
        if (!(e.getWhoClicked() instanceof Player p)) return;
        if (!(e.getInventory().getHolder() instanceof AdminMenu.Holder holder)) return;

        e.setCancelled(true);
        if (e.getRawSlot() < 0 || e.getRawSlot() >= e.getView().getTopInventory().getSize()) return;

        ItemStackLike item = new ItemStackLike(e.getCurrentItem());
        if (item.type == null) return;

        String page=holder.page();

        if (item.type == Material.BARRIER) {
            p.closeInventory();
            return;
        }

        if (item.type == Material.ARROW) {
            new AdminMenu(plugin).open(p);
            return;
        }

        AdminMenu menu=new AdminMenu(plugin);

        if ("main".equals(page)) {
            switch(e.getRawSlot()) {
                case 10 -> menu.openGeneral(p);
                case 12 -> menu.openComing(p,"§4§l💰 ÉCONOMIE",Material.GOLD_BLOCK,"§7Gestion économique via les commandes admin.");
                case 14 -> menu.openJobs(p);
                case 16 -> menu.openComing(p,"§4§l🏠 PROPRIÉTÉ",Material.PAPER,"§7Gestion des parcelles.");
                case 28 -> menu.openComing(p,"§4§l📹 SÉCURITÉ",Material.SPYGLASS,"§7Gestion des équipements de sécurité.");
                case 30 -> menu.openPlayers(p);
                case 32 -> menu.openLogs(p);
                case 34 -> menu.openComing(p,"§4§l🚨 STAFF",Material.REDSTONE_TORCH,"§7Outils staff.");
            }
            return;
        }

        // These buttons show the exact command to use; they no longer appear "dead".
        if ("general".equals(page) || "players".equals(page)) {
            switch(e.getRawSlot()) {
                case 11 -> p.sendMessage("§eCommande : §f/admin invsee <joueur>");
                case 13 -> p.sendMessage("§eCommande : §f/admin freeze <joueur>");
                case 15 -> p.sendMessage("§eCommande : §f/admin tp <joueur>");
            }
        } else if ("jobs".equals(page)) {
            switch(e.getRawSlot()) {
                case 11 -> p.sendMessage("§eCommande : §f/metier demande §7(chaque joueur voit sa demande)");
                case 13 -> p.sendMessage("§eCommande : §f/metier accepter <joueur>");
                case 15 -> p.sendMessage("§eCommande : §f/metier refuser <joueur>");
            }
        }
    }

    private static final class ItemStackLike {
        final Material type;
        ItemStackLike(org.bukkit.inventory.ItemStack item){this.type=item==null?null:item.getType();}
    }
}
