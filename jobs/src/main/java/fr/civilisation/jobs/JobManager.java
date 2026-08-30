package fr.civilisation.jobs;
import fr.civilisation.economy.EconomyApi;import org.bukkit.Material;import org.bukkit.entity.Player;import java.util.*;import java.util.concurrent.ConcurrentHashMap;
public final class JobManager{
 record Job(String id,String name,double salary,Map<Material,Integer> xp){}
 private final CivilisationJobs p;private final EconomyApi eco;private final Map<String,Job> defs=new LinkedHashMap<>();private final Map<UUID,String> current=new ConcurrentHashMap<>();private final Map<UUID,Long> xp=new ConcurrentHashMap<>();
 public JobManager(CivilisationJobs p,EconomyApi e){this.p=p;eco=e;load();}
 public void load(){var s=p.getConfig().getConfigurationSection("jobs");if(s==null)return;for(String id:s.getKeys(false)){Map<Material,Integer> m=new EnumMap<>(Material.class);var x=p.getConfig().getConfigurationSection("jobs."+id+".xp");if(x!=null)for(String k:x.getKeys(false)){Material mat=Material.matchMaterial(k);if(mat!=null)m.put(mat,x.getInt(k));}defs.put(id,new Job(id,p.getConfig().getString("jobs."+id+".display-name",id),p.getConfig().getDouble("jobs."+id+".salary"),m));}}
 public Collection<Job> all(){return defs.values();}public Job get(String id){return id==null?null:defs.get(id.toLowerCase());}public boolean choose(UUID u,String id){if(get(id)==null)return false;current.put(u,id.toLowerCase());return true;}public void leave(UUID u){current.remove(u);}public Job current(UUID u){return get(current.get(u));}
 public int addXp(UUID u,Material m){Job j=current(u);if(j==null)return 0;int a=j.xp().getOrDefault(m,0);if(a>0)xp.merge(u,(long)a,Long::sum);return a;}
 public long xp(UUID u){return xp.getOrDefault(u,0L);}public int level(UUID u){long n=xp(u);int l=1;while(l<50&&n>=100L*l){n-=100L*l;l++;}return l;}
 public void salaryTick(){long interval=p.getConfig().getLong("salary-interval-seconds",3600)*1000L;for(Player x:p.getServer().getOnlinePlayers()){Job j=current(x.getUniqueId());if(j!=null)eco.giveBank(x.getUniqueId(),j.salary(),"Salaire métier");}}
    private final Map<UUID, String> applications = new ConcurrentHashMap<>();
    private final Map<UUID, Long> lastApplication = new ConcurrentHashMap<>();

    public boolean apply(UUID uuid, String jobId) {
        if (get(jobId) == null) return false;
        applications.put(uuid, jobId.toLowerCase(Locale.ROOT));
        lastApplication.put(uuid, System.currentTimeMillis());
        return true;
    }

    public String application(UUID uuid) {
        return applications.get(uuid);
    }

    public boolean approve(UUID uuid) {
        String job = applications.remove(uuid);
        if (job == null) return false;
        return choose(uuid, job);
    }

    public boolean deny(UUID uuid) {
        return applications.remove(uuid) != null;
    }

    public long applicationTime(UUID uuid) {
        return lastApplication.getOrDefault(uuid, 0L);
    }

}
