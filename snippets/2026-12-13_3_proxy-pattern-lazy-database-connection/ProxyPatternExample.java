// Title: Proxy Pattern - Lazy Database Connection

// The Proxy pattern provides a surrogate object that controls access to another object.
// Use it for lazy initialization, access control, logging, or adding behavior without
// modifying the original object. Here, a proxy delays expensive database connections.

public class ProxyPatternExample {
    public static void main(String[] args) {
        DatabaseConnection proxy = new DatabaseConnectionProxy();
        
        System.out.println("Proxy created (connection not established yet)");
        System.out.println();
        
        System.out.println("First query - establishing connection...");
        System.out.println(proxy.query("SELECT * FROM users"));
        System.out.println();
        
        System.out.println("Second query - reusing existing connection...");
        System.out.println(proxy.query("SELECT * FROM products"));
        System.out.println();
        
        System.out.println("Connection closed");
        proxy.close();
    }
}

interface DatabaseConnection {
    String query(String sql);
    void close();
}

class RealDatabaseConnection implements DatabaseConnection {
    private boolean connected;
    
    public RealDatabaseConnection() {
        System.out.println("  [EXPENSIVE] Connecting to database...");
        this.connected = true;
    }
    
    @Override
    public String query(String sql) {
        if (!connected) throw new IllegalStateException("Not connected");
        return "Result: " + sql;
    }
    
    @Override
    public void close() {
        connected = false;
        System.out.println("  [EXPENSIVE] Disconnecting from database...");
    }
}

class DatabaseConnectionProxy implements DatabaseConnection {
    private RealDatabaseConnection realConnection;
    
    @Override
    public String query(String sql) {
        if (realConnection == null) {
            realConnection = new RealDatabaseConnection();
        }
        return realConnection.query(sql);
    }
    
    @Override
    public void close() {
        if (realConnection != null) {
            realConnection.close();
        }
    }
}
