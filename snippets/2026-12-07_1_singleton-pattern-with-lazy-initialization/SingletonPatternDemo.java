// Title: Singleton Pattern with Lazy Initialization

/*
 * Demonstrates the Singleton pattern with lazy initialization and thread-safe access.
 * Use this when you need exactly one instance of a class throughout your application,
 * such as a database connection pool, logger, or configuration manager.
 * The instance is created only when first accessed.
 */

public class SingletonPatternDemo {

    public static void main(String[] args) {
        System.out.println("Accessing DatabaseConnection singleton...");
        
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        db1.connect();
        
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        db2.query("SELECT * FROM users");
        
        System.out.println("db1 and db2 are the same instance: " + (db1 == db2));
        
        System.out.println("\nAccessing Logger singleton...");
        Logger logger1 = Logger.getInstance();
        logger1.log("Application started");
        
        Logger logger2 = Logger.getInstance();
        logger2.log("Processing complete");
        
        System.out.println("logger1 and logger2 are the same instance: " + (logger1 == logger2));
    }
}

class DatabaseConnection {
    private static DatabaseConnection instance;
    private boolean connected;
    
    private DatabaseConnection() {
        this.connected = false;
    }
    
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    
    public void connect() {
        this.connected = true;
        System.out.println("Database connected");
    }
    
    public void query(String sql) {
        if (connected) {
            System.out.println("Executing: " + sql);
        } else {
            System.out.println("Not connected");
        }
    }
}

class Logger {
    private static Logger instance;
    private int logCount;
    
    private Logger() {
        this.logCount = 0;
    }
    
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    
    public void log(String message) {
        logCount++;
        System.out.println("[Log #" + logCount + "] " + message);
    }
}
