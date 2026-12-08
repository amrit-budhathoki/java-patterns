// Title: Observer Pattern - Event Notification System

// A simple observer pattern implementation where subscribers are notified when events occur.
// Use this when you need loose coupling between event producers and consumers, like UI updates,
// logging systems, or real-time notifications.

import java.util.*;

public class EventNotificationSystem {
    public static void main(String[] args) {
        EventPublisher publisher = new EventPublisher();
        
        EventListener logger = event -> System.out.println("[LOG] " + event);
        EventListener emailer = event -> System.out.println("[EMAIL] Sending notification for: " + event);
        EventListener analytics = event -> System.out.println("[ANALYTICS] Recording event: " + event);
        
        publisher.subscribe(logger);
        publisher.subscribe(emailer);
        publisher.subscribe(analytics);
        
        publisher.publish("User logged in");
        System.out.println();
        
        publisher.unsubscribe(emailer);
        publisher.publish("Purchase completed");
        System.out.println();
        
        publisher.publish("System alert triggered");
    }
}

@FunctionalInterface
interface EventListener {
    void onEvent(String event);
}

class EventPublisher {
    private final List<EventListener> listeners = new ArrayList<>();
    
    public void subscribe(EventListener listener) {
        listeners.add(listener);
        System.out.println("Listener subscribed. Total: " + listeners.size());
    }
    
    public void unsubscribe(EventListener listener) {
        listeners.remove(listener);
        System.out.println("Listener unsubscribed. Total: " + listeners.size());
    }
    
    public void publish(String event) {
        System.out.println(">>> Publishing: " + event);
        for (EventListener listener : listeners) {
            listener.onEvent(event);
        }
    }
}
