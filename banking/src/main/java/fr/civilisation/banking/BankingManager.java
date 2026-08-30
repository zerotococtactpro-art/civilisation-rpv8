package fr.civilisation.banking;

import org.bukkit.Location;
import java.util.*;

public final class BankingManager {
    public record Zone(String name,String world,int minX,int minY,int minZ,int maxX,int maxY,int maxZ) {
        public boolean contains(Location l) {
            return l.getWorld()!=null && l.getWorld().getName().equals(world)
                && l.getBlockX()>=minX && l.getBlockX()<=maxX
                && l.getBlockY()>=minY && l.getBlockY()<=maxY
                && l.getBlockZ()>=minZ && l.getBlockZ()<=maxZ;
        }
    }

    private final Map<String,Zone> zones=new LinkedHashMap<>();
    public void create(String name,Location a,Location b){
        zones.put(name.toLowerCase(Locale.ROOT),new Zone(name,a.getWorld().getName(),
            Math.min(a.getBlockX(),b.getBlockX()),Math.min(a.getBlockY(),b.getBlockY()),Math.min(a.getBlockZ(),b.getBlockZ()),
            Math.max(a.getBlockX(),b.getBlockX()),Math.max(a.getBlockY(),b.getBlockY()),Math.max(a.getBlockZ(),b.getBlockZ())));
    }
    public void remove(String name){zones.remove(name.toLowerCase(Locale.ROOT));}
    public boolean inside(Location l){return zones.values().stream().anyMatch(z->z.contains(l));}
    public Collection<Zone> zones(){return Collections.unmodifiableCollection(zones.values());}
}
