// Title: Thread Pool with Batch Task Processing

// Demonstrates using ExecutorService to process batches of tasks with a fixed thread pool.
// Use this when you need to execute many independent tasks concurrently with controlled resource usage.

import java.util.concurrent.*;

public class ThreadPoolBatchProcessing {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int poolSize = 3;
        int taskCount = 10;
        
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        
        System.out.println("Submitting " + taskCount + " tasks to pool of " + poolSize + " threads\n");
        
        CompletionService<String> completionService = new ExecutorCompletionService<>(executor);
        
        for (int i = 1; i <= taskCount; i++) {
            final int taskId = i;
            completionService.submit(() -> processTask(taskId));
        }
        
        System.out.println("Tasks submitted. Processing results as they complete:\n");
        
        for (int i = 0; i < taskCount; i++) {
            Future<String> result = completionService.take();
            System.out.println(result.get());
        }
        
        executor.shutdown();
        boolean terminated = executor.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("\nExecutor terminated: " + terminated);
    }
    
    static String processTask(int taskId) {
        try {
            long duration = (long) (Math.random() * 1000);
            Thread.sleep(duration);
            return "Task " + taskId + " completed in " + duration + "ms on " + 
                   Thread.currentThread().getName();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Task " + taskId + " interrupted";
        }
    }
}
