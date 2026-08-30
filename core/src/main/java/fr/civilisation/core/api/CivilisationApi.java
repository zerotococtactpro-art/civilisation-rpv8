package fr.civilisation.core.api;
import fr.civilisation.core.data.Database;
import java.util.UUID;
public final class CivilisationApi {
  private final Database db;
  public CivilisationApi(Database db){this.db=db;}
  public Database database(){return db;}
  public void ensureProfile(UUID id,String name){db.ensureProfile(id,name);}
  public boolean hasProfile(UUID id){return db.hasProfile(id);}
  public void audit(UUID actor,String action,String target,String details){db.audit(actor,action,target,details);}
}
