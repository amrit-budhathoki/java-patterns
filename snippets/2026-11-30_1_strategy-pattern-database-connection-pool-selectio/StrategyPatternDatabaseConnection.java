// Title: Strategy Pattern - Database Connection Pool Selection

// Demonstrates the Strategy pattern for selecting different database connection strategies
// Use this when you need to swap between different algorithms/implementations at runtime
// (e.g., different connection pooling strategies, caching approaches, or authentication methods)

interface ConnectionStrategy {
    String connect();
}

class SingleConnectionStrategy implements ConnectionStrategy {
    @Override
    public String connect() {
        return "Connected using single persistent connection";
    }
}

class PooledConnectionStrategy implements ConnectionStrategy {
    @Override
    public String connect() {
        return "Connected using connection pool (10 connections)";
    }
}

class LazyConnectionStrategy implements ConnectionStrategy {
    @Override
    public String connect() {
        return "Connected on-demand with lazy initialization";
    }
}

class Database {
    private final ConnectionStrategy strategy;
    
    public Database(ConnectionStrategy strategy) {
        this.strategy = strategy;
    }
    
    public void executeQuery(String query) {
        System.out.println(strategy.connect());
        System.out.println("Executing: " + query);
        System.out.println();
    }
}

public class StrategyPatternDatabaseConnection {
    public static void main(String[] args) {
        System.out.println("=== Database Connection Strategies ===\n");
        
        Database db1 = new Database(new SingleConnectionStrategy());
        db1.executeQuery("SELECT * FROM users");
        
        Database db2 = new Database(new PooledConnectionStrategy());
        db2.executeQuery("SELECT * FROM products");
        
        Database db3 = new Database(new LazyConnectionStrategy());
        db3.executeQuery("SELECT * FROM orders");
        
        System.out.println("All strategies executed successfully!");
    }
}
