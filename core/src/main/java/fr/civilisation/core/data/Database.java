package fr.civilisation.core.data;
import org.bukkit.plugin.Plugin;
import java.io.File; import java.sql.*; import java.util.UUID;
public final class Database implements AutoCloseable {
  private final Plugin plugin; private Connection c;
  public Database(Plugin p){plugin=p;}
  public void open(){try{
    if(!plugin.getDataFolder().exists()) plugin.getDataFolder().mkdirs();
    c=DriverManager.getConnection("jdbc:sqlite:"+new File(plugin.getDataFolder(),"civilisation.db"));
    try(Statement s=c.createStatement()){s.execute("PRAGMA journal_mode=WAL");s.execute("PRAGMA foreign_keys=ON");}
  }catch(SQLException e){throw new IllegalStateException(e);}}
  public void migrate(){
    exec("CREATE TABLE IF NOT EXISTS players(uuid TEXT PRIMARY KEY,name TEXT NOT NULL,first_join INTEGER NOT NULL,last_seen INTEGER NOT NULL)");
    exec("CREATE TABLE IF NOT EXISTS audit_log(id INTEGER PRIMARY KEY AUTOINCREMENT,actor_uuid TEXT,action TEXT NOT NULL,target TEXT,details TEXT,created_at INTEGER NOT NULL)");
  }
  public boolean hasProfile(UUID id){try(PreparedStatement p=c.prepareStatement("SELECT 1 FROM players WHERE uuid=?")){p.setString(1,id.toString());try(ResultSet r=p.executeQuery()){return r.next();}}catch(SQLException e){throw new IllegalStateException(e);}}
  public void ensureProfile(UUID id,String name){long n=System.currentTimeMillis();try(PreparedStatement p=c.prepareStatement("INSERT INTO players(uuid,name,first_join,last_seen) VALUES(?,?,?,?) ON CONFLICT(uuid) DO UPDATE SET name=excluded.name,last_seen=excluded.last_seen")){p.setString(1,id.toString());p.setString(2,name);p.setLong(3,n);p.setLong(4,n);p.executeUpdate();}catch(SQLException e){throw new IllegalStateException(e);}}
  public void audit(UUID a,String action,String target,String details){try(PreparedStatement p=c.prepareStatement("INSERT INTO audit_log(actor_uuid,action,target,details,created_at) VALUES(?,?,?,?,?)")){p.setString(1,a==null?null:a.toString());p.setString(2,action);p.setString(3,target);p.setString(4,details);p.setLong(5,System.currentTimeMillis());p.executeUpdate();}catch(SQLException e){throw new IllegalStateException(e);}}
  private void exec(String s){try(Statement x=c.createStatement()){x.executeUpdate(s);}catch(SQLException e){throw new IllegalStateException(e);}}
  public void close(){if(c!=null)try{c.close();}catch(SQLException ignored){}}
}
