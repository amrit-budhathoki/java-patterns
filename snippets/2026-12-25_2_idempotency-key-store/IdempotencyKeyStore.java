// Title: Idempotency Key Store

// An idempotency key store prevents duplicate processing of requests by storing
// the result of operations keyed by a unique identifier. Use this when you need
// to safely retry requests without causing side effects (e.g., duplicate payments).

import java.util.*;
import java.util.concurrent.*;

public class IdempotencyKeyStore {
    public static void main(String[] args) {
        IdempotencyStore store = new IdempotencyStore();
        
        // First request with key "order-123"
        String result1 = store.execute("order-123", () -> processPayment(100));
        System.out.println("First call: " + result1);
        
        // Retry with same key - returns cached result
        String result2 = store.execute("order-123", () -> processPayment(100));
        System.out.println("Retry call: " + result2);
        
        // Different key - executes new operation
        String result3 = store.execute("order-456", () -> processPayment(200));
        System.out.println("New key call: " + result3);
        
        // Expired entry executes again
        store.setExpiration("order-123", 0);
        String result4 = store.execute("order-123", () -> processPayment(100));
        System.out.println("After expiration: " + result4);
    }
    
    private static String processPayment(int amount) {
        return "Payment of $" + amount + " processed at " + System.currentTimeMillis();
    }
}

record StoredResult(String value, long expiresAt) {}

class IdempotencyStore {
    private final Map<String, StoredResult> store = new ConcurrentHashMap<>();
    private long defaultTtlMs = 300000; // 5 minutes
    
    public String execute(String idempotencyKey, ThrowingSupplier<String> operation) {
        long now = System.currentTimeMillis();
        
        StoredResult stored = store.get(idempotencyKey);
        if (stored != null && now < stored.expiresAt()) {
            System.out.println("  [Cache hit]");
            return stored.value();
        }
        
        try {
            String result = operation.get();
            store.put(idempotencyKey, new StoredResult(result, now + defaultTtlMs));
            return result;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    public void setExpiration(String key, long ttlMs) {
        StoredResult existing = store.get(key);
        if (existing != null) {
            store.put(key, new StoredResult(existing.value(), System.currentTimeMillis() + ttlMs));
        }
    }
}

interface ThrowingSupplier<T> {
    T get() throws Exception;
}
