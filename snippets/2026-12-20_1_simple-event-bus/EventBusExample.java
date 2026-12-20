// Title: Simple Event Bus

// A lightweight event bus that allows objects to publish and subscribe to events.
// Use this when you need loose coupling between components that communicate through events.

import java.util.*;

public class EventBusExample {
    public static void main(String[] args) {
        EventBus bus = new EventBus();
        
        UserService userService = new UserService(bus);
        EmailService emailService = new EmailService();
        LoggingService loggingService = new LoggingService();
        
        bus.subscribe(UserCreatedEvent.class, emailService);
        bus.subscribe(UserCreatedEvent.class, loggingService);
        
        userService.createUser("alice@example.com");
        userService.createUser("bob@example.com");
    }
}

class EventBus {
    private final Map<Class<?>, List<EventHandler<?>>> handlers = new HashMap<>();
    
    <T> void subscribe(Class<T> eventType, EventHandler<T> handler) {
        handlers.computeIfAbsent(eventType, k -> new ArrayList<>()).add(handler);
    }
    
    <T> void publish(T event) {
        List<EventHandler<?>> eventHandlers = handlers.get(event.getClass());
        if (eventHandlers != null) {
            for (EventHandler<?> handler : eventHandlers) {
                @SuppressWarnings("unchecked")
                EventHandler<T> typedHandler = (EventHandler<T>) handler;
                typedHandler.handle(event);
            }
        }
    }
}

interface EventHandler<T> {
    void handle(T event);
}

record UserCreatedEvent(String email) {}

class UserService {
    private final EventBus bus;
    
    UserService(EventBus bus) {
        this.bus = bus;
    }
    
    void createUser(String email) {
        System.out.println("Creating user: " + email);
        bus.publish(new UserCreatedEvent(email));
    }
}

class EmailService implements EventHandler<UserCreatedEvent> {
    @Override
    public void handle(UserCreatedEvent event) {
        System.out.println("  [EmailService] Sending welcome email to " + event.email());
    }
}

class LoggingService implements EventHandler<UserCreatedEvent> {
    @Override
    public void handle(UserCreatedEvent event) {
        System.out.println("  [LoggingService] User created: " + event.email());
    }
}
