package fr.civilisation.security;
import org.bukkit.*;import org.bukkit.command.*;import org.bukkit.entity.Player;import org.bukkit.inventory.*;
public final class SecurityCommand implements CommandExecutor{
 private final CivilisationSecurity p;public SecurityCommand(CivilisationSecurity p){this.p=p;}
 public boolean onCommand(CommandSender s,Command c,String l,String[] a){if(!(s instanceof Player x))return true;Inventory i=Bukkit.createInventory(null,27,"§8§l🔐 SÉCURITÉ");for(String id:p.getConfig().getConfigurationSection("items").getKeys(false)){String path="items."+id;Material m=switch(id){case "camera"->Material.SPYGLASS;case "alarm"->Material.BELL;case "detector"->Material.SCULK_SENSOR;default->Material.CHEST;};ItemStack it=new ItemStack(m);var meta=it.getItemMeta();meta.setDisplayName("§6"+p.getConfig().getString(path+".name"));meta.setLore(java.util.List.of("§7Prix : §a"+p.getConfig().getDouble(path+".price")+" CR","§eCliquez pour acheter"));it.setItemMeta(meta);i.addItem(it);}x.openInventory(i);return true;}
}
