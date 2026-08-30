package fr.civilisation.banking;

import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.*;

public final class BankMenu {
    public enum Action { DEPOSIT, WITHDRAW, CLOSE }
    public record Holder(Action action) implements InventoryHolder { public Inventory getInventory(){return null;} }

    private final CivilisationBanking p;
    public BankMenu(CivilisationBanking p){this.p=p;}

    public void open(Player x){
        Inventory inv=Bukkit.createInventory(new Holder(null),27,"§1§l🏦 AGENCE BANCAIRE");
        item(inv,10,Material.GOLD_INGOT,"§6💵 Liquide",List.of("§7Sur vous : §f"+fmt(p.economy().liquid(x.getUniqueId()))+" CR"));
        item(inv,12,Material.EMERALD,"§a💳 Compte bancaire",List.of("§7Solde : §f"+fmt(p.economy().bank(x.getUniqueId()))+" CR"));
        item(inv,14,Material.HOPPER,"§e⬇ Déposer",List.of("§7Déposez votre argent liquide"));
        item(inv,16,Material.DISPENSER,"§b⬆ Retirer",List.of("§7Retirez de l'argent du compte"));
        item(inv,22,Material.BARRIER,"§cFermer",List.of());
        x.openInventory(inv);
    }

    private void item(Inventory i,int slot,Material m,String n,List<String> lore){
        ItemStack it=new ItemStack(m);ItemMeta meta=it.getItemMeta();
        meta.setDisplayName(n);meta.setLore(lore);it.setItemMeta(meta);i.setItem(slot,it);
    }
    private String fmt(double n){return String.format(Locale.US,"%,.2f",n);}
}
