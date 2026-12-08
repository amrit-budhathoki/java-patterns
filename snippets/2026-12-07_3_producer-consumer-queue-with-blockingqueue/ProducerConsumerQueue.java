// Title: Producer Consumer Queue with BlockingQueue

// A thread-safe queue pattern where producer threads add items and consumer threads
// process them. Uses Java's BlockingQueue for automatic synchronization. Useful when
// you need to decouple production and consumption rates in multi-threaded systems.

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ProducerConsumerQueue {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<String> queue = new LinkedBlockingQueue<>(5);
        
        Thread producer = new Thread(new Producer(queue), "Producer");
        Thread consumer = new Thread(new Consumer(queue), "Consumer");
        
        producer.start();
        consumer.start();
        
        producer.join();
        consumer.join();
        
        System.out.println("Done!");
    }
}

class Producer implements Runnable {
    private final BlockingQueue<String> queue;
    
    Producer(BlockingQueue<String> queue) {
        this.queue = queue;
    }
    
    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                String item = "Item-" + i;
                queue.put(item);
                System.out.println("Produced: " + item);
                Thread.sleep(100);
            }
            queue.put("END");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumer implements Runnable {
    private final BlockingQueue<String> queue;
    
    Consumer(BlockingQueue<String> queue) {
        this.queue = queue;
    }
    
    @Override
    public void run() {
        try {
            while (true) {
                String item = queue.take();
                if ("END".equals(item)) {
                    System.out.println("Consumer finished");
                    break;
                }
                System.out.println("Consumed: " + item);
                Thread.sleep(150);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
