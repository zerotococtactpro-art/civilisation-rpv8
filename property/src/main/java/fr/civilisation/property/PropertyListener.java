package fr.civilisation.property;
import org.bukkit.event.*;import org.bukkit.event.block.*;
public final class PropertyListener implements Listener{
 private final CivilisationProperty p;public PropertyListener(CivilisationProperty p){this.p=p;}
 @EventHandler public void breakBlock(BlockBreakEvent e){if(!p.manager().allowed(e.getPlayer(),e.getBlock().getLocation())){e.setCancelled(true);e.getPlayer().sendMessage("§c🚫 Cette parcelle est protégée.");}}
 @EventHandler public void placeBlock(BlockPlaceEvent e){if(!p.manager().allowed(e.getPlayer(),e.getBlock().getLocation())){e.setCancelled(true);e.getPlayer().sendMessage("§c🚫 Cette parcelle est protégée.");}}
}
