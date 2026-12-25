// Title: In-Memory Cache with Expiry

// A thread-safe cache that automatically evicts entries after a specified TTL (time-to-live).
// Useful for caching frequently accessed data that becomes stale over time, such as API responses,
// database query results, or computed values, without requiring external cache libraries.

import java.util.*;
import java.util.concurrent.*;

public class ExpiringCache {
    public static void main(String[] args) throws InterruptedException {
        Cache<String, String> cache = new Cache<>(500);
        
        cache.put("user:1", "Alice");
        cache.put("user:2", "Bob");
        cache.put("user:3", "Charlie");
        
        System.out.println("After insertion:");
        System.out.println("user:1 = " + cache.get("user:1"));
        System.out.println("user:2 = " + cache.get("user:2"));
        System.out.println("Cache size: " + cache.size());
        
        System.out.println("\nWaiting 600ms for entries to expire...");
        Thread.sleep(600);
        
        System.out.println("\nAfter expiry:");
        System.out.println("user:1 = " + cache.get("user:1"));
        System.out.println("user:2 = " + cache.get("user:2"));
        System.out.println("Cache size: " + cache.size());
        
        cache.put("user:4", "Diana");
        System.out.println("\nAfter adding new entry:");
        System.out.println("user:4 = " + cache.get("user:4"));
        System.out.println("Cache size: " + cache.size());
    }
}

class Cache<K, V> {
    private static class Entry<V> {
        V value;
        long expiryTime;
        
        Entry(V value, long ttlMs) {
            this.value = value;
            this.expiryTime = System.currentTimeMillis() + ttlMs;
        }
        
        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }
    
    private final Map<K, Entry<V>> store = new ConcurrentHashMap<>();
    private final long ttlMs;
    
    Cache(long ttlMs) {
        this.ttlMs = ttlMs;
    }
    
    void put(K key, V value) {
        store.put(key, new Entry<>(value, ttlMs));
    }
    
    V get(K key) {
        Entry<V> entry = store.get(key);
        if (entry == null) {
            return null;
        }
        if (entry.isExpired()) {
            store.remove(key);
            return null;
        }
        return entry.value;
    }
    
    int size() {
        store.entrySet().removeIf(e -> e.getValue().isExpired());
        return store.size();
    }
}
