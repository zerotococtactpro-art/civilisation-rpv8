package fr.civilisation.core.listener;
import fr.civilisation.core.CivilisationCore; import org.bukkit.event.*; import org.bukkit.event.player.PlayerJoinEvent;
public final class JoinListener implements Listener{
 private final CivilisationCore p; public JoinListener(CivilisationCore p){this.p=p;}
 @EventHandler public void join(PlayerJoinEvent e){var x=e.getPlayer();boolean first=!p.api().hasProfile(x.getUniqueId());p.api().ensureProfile(x.getUniqueId(),x.getName());if(first){p.api().audit(x.getUniqueId(),"FIRST_JOIN",x.getName(),"Profil créé");x.sendMessage("§6Bienvenue dans §fCivilisation§6 !");}}
}
