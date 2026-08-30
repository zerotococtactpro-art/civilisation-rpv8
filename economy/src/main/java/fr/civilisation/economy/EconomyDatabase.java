package fr.civilisation.economy;

import org.bukkit.plugin.Plugin;
import java.io.File;
import java.sql.*;
import java.util.UUID;

public final class EconomyDatabase implements AutoCloseable {
    private final Plugin plugin;
    private Connection connection;

    public EconomyDatabase(Plugin plugin) { this.plugin = plugin; }

    public void open() {
        try {
            if (!plugin.getDataFolder().exists()) plugin.getDataFolder().mkdirs();
            connection = DriverManager.getConnection(
                "jdbc:sqlite:" + new File(plugin.getDataFolder(), "economy.db").getAbsolutePath()
            );
            try (Statement s = connection.createStatement()) {
                s.execute("PRAGMA journal_mode=WAL");
                s.execute("PRAGMA foreign_keys=ON");
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Impossible d'ouvrir economy.db", e);
        }
    }

    public void migrate() {
        execute("CREATE TABLE IF NOT EXISTS accounts (" +
            "uuid TEXT PRIMARY KEY, liquid REAL NOT NULL DEFAULT 0, " +
            "bank REAL NOT NULL DEFAULT 0, updated_at INTEGER NOT NULL)");
        execute("CREATE TABLE IF NOT EXISTS transactions (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, actor_uuid TEXT, " +
            "type TEXT NOT NULL, amount REAL NOT NULL, note TEXT, created_at INTEGER NOT NULL)");
    }

    private void ensure(UUID u) {
        try (PreparedStatement p = connection.prepareStatement(
            "INSERT INTO accounts(uuid,updated_at) VALUES(?,?) ON CONFLICT(uuid) DO NOTHING")) {
            p.setString(1, u.toString());
            p.setLong(2, System.currentTimeMillis());
            p.executeUpdate();
        } catch (SQLException e) { throw new IllegalStateException(e); }
    }

    public double balance(UUID u, String field) {
        ensure(u);
        try (PreparedStatement p = connection.prepareStatement(
            "SELECT " + field + " FROM accounts WHERE uuid=?")) {
            p.setString(1, u.toString());
            try (ResultSet r=p.executeQuery()) { return r.next() ? r.getDouble(1) : 0; }
        } catch (SQLException e) { throw new IllegalStateException(e); }
    }

    public void set(UUID u, String field, double value) {
        ensure(u);
        try (PreparedStatement p=connection.prepareStatement(
            "UPDATE accounts SET " + field + "=?,updated_at=? WHERE uuid=?")) {
            p.setDouble(1,value); p.setLong(2,System.currentTimeMillis()); p.setString(3,u.toString());
            p.executeUpdate();
        } catch(SQLException e){throw new IllegalStateException(e);}
    }

    public void transaction(UUID actor, String type, double amount, String note) {
        try(PreparedStatement p=connection.prepareStatement(
            "INSERT INTO transactions(actor_uuid,type,amount,note,created_at) VALUES(?,?,?,?,?)")) {
            p.setString(1, actor == null ? null : actor.toString());
            p.setString(2,type); p.setDouble(3,amount); p.setString(4,note);
            p.setLong(5,System.currentTimeMillis()); p.executeUpdate();
        }catch(SQLException e){throw new IllegalStateException(e);}
    }

    private void execute(String sql){
        try(Statement s=connection.createStatement()){s.executeUpdate(sql);}
        catch(SQLException e){throw new IllegalStateException(e);}
    }

    @Override public void close(){if(connection!=null)try{connection.close();}catch(SQLException ignored){}}
}
