// Title: Producer Consumer Queue with LinkedList

// A thread-safe queue implementation where producers add items and consumers remove them.
// Use this when you need a simple bounded queue for coordinating work between threads
// without external dependencies like BlockingQueue.

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumerQueue {
    public static void main(String[] args) throws InterruptedException {
        SimpleQueue<String> queue = new SimpleQueue<>(5);
        
        Thread producer = new Thread(() -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    queue.enqueue("Item-" + i);
                    System.out.println("Produced: Item-" + i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        Thread consumer = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                try {
                    String item = queue.dequeue();
                    System.out.println("Consumed: " + item);
                    Thread.sleep(250);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });
        
        producer.start();
        consumer.start();
        
        producer.join();
        consumer.join();
        System.out.println("Done!");
    }
}

class SimpleQueue<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;
    
    SimpleQueue(int capacity) {
        this.capacity = capacity;
    }
    
    synchronized void enqueue(T item) throws InterruptedException {
        while (queue.size() >= capacity) {
            wait();
        }
        queue.add(item);
        notifyAll();
    }
    
    synchronized T dequeue() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }
        T item = queue.remove();
        notifyAll();
        return item;
    }
}
