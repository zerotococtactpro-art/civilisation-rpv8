package fr.civilisation.property;
import fr.civilisation.economy.EconomyApi;import org.bukkit.*;import org.bukkit.entity.Player;import java.util.*;
public final class PropertyManager{
 record Plot(UUID owner,String world,int cx,int cz){}
 private final CivilisationProperty p;private final EconomyApi eco;private final Map<String,Plot> plots=new HashMap<>();
 public PropertyManager(CivilisationProperty p,EconomyApi e){this.p=p;eco=e;}
 private int grid(int c){int s=p.getConfig().getInt("size-chunks",4);return Math.floorDiv(c,s)*s;}
 private String key(Location l){return l.getWorld().getName()+":"+grid(l.getChunk().getX())+":"+grid(l.getChunk().getZ());}
 public Plot at(Location l){return plots.get(key(l));}
 public boolean buy(org.bukkit.entity.Player x){if(at(x.getLocation())!=null)return false;double price=p.getConfig().getDouble("price");if(!eco.takeBank(x.getUniqueId(),price,"Achat parcelle"))return false;plots.put(key(x.getLocation()),new Plot(x.getUniqueId(),x.getWorld().getName(),grid(x.getChunk().getX()),grid(x.getChunk().getZ())));return true;}
 public boolean allowed(org.bukkit.entity.Player x,Location l){Plot q=at(l);return q==null||q.owner().equals(x.getUniqueId())||x.hasPermission("civilisation.property.admin");}
}
