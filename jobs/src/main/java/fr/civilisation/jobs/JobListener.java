package fr.civilisation.jobs;
import org.bukkit.event.*;import org.bukkit.event.block.BlockBreakEvent;
public final class JobListener implements Listener{
 private final CivilisationJobs p;public JobListener(CivilisationJobs p){this.p=p;p.getServer().getScheduler().runTaskTimer(p,p.jobs()::salaryTick,20L*3600,20L*p.getConfig().getLong("salary-interval-seconds",3600));}
 @EventHandler(ignoreCancelled=true)public void breakBlock(BlockBreakEvent e){int xp=p.jobs().addXp(e.getPlayer().getUniqueId(),e.getBlock().getType());if(xp>0)e.getPlayer().sendActionBar("§b+"+xp+" XP métier");}
}
