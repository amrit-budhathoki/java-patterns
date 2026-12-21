// Title: Simple Circuit Breaker

// A circuit breaker prevents cascading failures by stopping calls to a failing service.
// It has three states: CLOSED (normal), OPEN (failing, reject calls), HALF_OPEN (testing recovery).
// Use it to protect against repeated calls to failing external services or resources.

public class SimpleCircuitBreaker {
    public static void main(String[] args) {
        CircuitBreaker breaker = new CircuitBreaker(3, 1000);
        
        System.out.println("State: " + breaker.getState());
        
        for (int i = 0; i < 5; i++) {
            try {
                breaker.call(() -> {
                    throw new RuntimeException("Service error");
                });
            } catch (CircuitBreakerOpenException e) {
                System.out.println("Circuit OPEN - request rejected");
            } catch (Exception e) {
                System.out.println("Service failed: " + e.getMessage());
            }
            System.out.println("State: " + breaker.getState() + ", Failures: " + breaker.failureCount);
        }
        
        System.out.println("\nWaiting for circuit to half-open...");
        try { Thread.sleep(1500); } catch (InterruptedException e) {}
        
        System.out.println("State: " + breaker.getState());
        
        try {
            breaker.call(() -> System.out.println("Success! Circuit recovering."));
            System.out.println("State: " + breaker.getState());
        } catch (Exception e) {
            System.out.println("Still failing");
        }
    }
}

class CircuitBreakerOpenException extends RuntimeException {}

enum CircuitState {
    CLOSED, OPEN, HALF_OPEN
}

class CircuitBreaker {
    private CircuitState state = CircuitState.CLOSED;
    int failureCount = 0;
    private final int failureThreshold;
    private final long resetTimeout;
    private long lastFailureTime = 0;
    
    CircuitBreaker(int failureThreshold, long resetTimeout) {
        this.failureThreshold = failureThreshold;
        this.resetTimeout = resetTimeout;
    }
    
    void call(Operation operation) throws Exception {
        if (state == CircuitState.OPEN) {
            if (System.currentTimeMillis() - lastFailureTime > resetTimeout) {
                state = CircuitState.HALF_OPEN;
                failureCount = 0;
            } else {
                throw new CircuitBreakerOpenException();
            }
        }
        
        try {
            operation.execute();
            if (state == CircuitState.HALF_OPEN) {
                state = CircuitState.CLOSED;
                failureCount = 0;
            }
        } catch (Exception e) {
            failureCount++;
            lastFailureTime = System.currentTimeMillis();
            if (failureCount >= failureThreshold) {
                state = CircuitState.OPEN;
            }
            throw e;
        }
    }
    
    CircuitState getState() {
        return state;
    }
}

interface Operation {
    void execute() throws Exception;
}
