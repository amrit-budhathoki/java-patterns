// Title: Read-Write Lock for Concurrent Data Access

// A ReadWriteLock allows multiple threads to read data simultaneously while ensuring
// exclusive access for writes. Use this when you have frequent reads and occasional writes
// to avoid unnecessary contention that a simple synchronized block would cause.

import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteLockExample {
    public static void main(String[] args) throws InterruptedException {
        UserCache cache = new UserCache();
        
        // Start multiple reader threads
        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                for (int j = 0; j < 5; j++) {
                    cache.getUser(1);
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                }
            }, "Reader-" + i).start();
        }
        
        // Start a writer thread
        new Thread(() -> {
            for (int i = 0; i < 2; i++) {
                try { Thread.sleep(150); } catch (InterruptedException e) {}
                cache.updateUser(1, "User-" + i);
            }
        }, "Writer").start();
        
        Thread.sleep(2000);
        System.out.println("Demo complete");
    }
}

class UserCache {
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private String user = "User-0";
    
    public String getUser(int id) {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reading: " + user);
            Thread.sleep(50);
            return user;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return null;
        } finally {
            lock.readLock().unlock();
        }
    }
    
    public void updateUser(int id, String newName) {
        lock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " writing: " + newName);
            Thread.sleep(100);
            user = newName;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.writeLock().unlock();
        }
    }
}
