package fr.civilisation.banking;

import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.*;
import org.bukkit.event.inventory.InventoryClickEvent;

public final class BankListener implements Listener {
    private final CivilisationBanking p;
    public BankListener(CivilisationBanking p){this.p=p;}

    @EventHandler public void click(InventoryClickEvent e){
        if(!(e.getWhoClicked() instanceof Player x))return;
        if(!(e.getInventory().getHolder() instanceof BankMenu.Holder))return;
        e.setCancelled(true);
        var item=e.getCurrentItem();
        if(item==null)return;

        if(item.getType()==Material.BARRIER){x.closeInventory();return;}

        if(item.getType()==Material.HOPPER){
            double amount=Math.min(1000,p.economy().liquid(x.getUniqueId()));
            if(amount>0&&p.economy().deposit(x.getUniqueId(),amount))
                x.sendMessage("§aDépôt de §f"+fmt(amount)+" CR §aeffectué.");
            else x.sendMessage("§cAucun dépôt possible.");
            x.closeInventory();
        }

        if(item.getType()==Material.DISPENSER){
            double amount=Math.min(1000,p.economy().bank(x.getUniqueId()));
            if(amount>0&&p.economy().withdraw(x.getUniqueId(),amount))
                x.sendMessage("§aRetrait de §f"+fmt(amount)+" CR §aeffectué.");
            else x.sendMessage("§cRetrait impossible.");
            x.closeInventory();
        }
    }
    private String fmt(double n){return String.format(java.util.Locale.US,"%,.2f",n);}
}
