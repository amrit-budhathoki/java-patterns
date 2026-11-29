// Title: Strategy Pattern - Notification Delivery

// The Strategy pattern defines a family of algorithms, encapsulates each one,
// and makes them interchangeable. Use it when you have multiple ways to perform
// a task and want to select the algorithm at runtime based on context.
// Example: different notification delivery methods (email, SMS, push notification).

public class NotificationStrategyDemo {
    
    interface NotificationStrategy {
        void send(String message, String recipient);
    }
    
    static class EmailNotification implements NotificationStrategy {
        @Override
        public void send(String message, String recipient) {
            System.out.println("[EMAIL] Sending to " + recipient + ": " + message);
        }
    }
    
    static class SmsNotification implements NotificationStrategy {
        @Override
        public void send(String message, String recipient) {
            System.out.println("[SMS] Sending to " + recipient + ": " + message);
        }
    }
    
    static class PushNotification implements NotificationStrategy {
        @Override
        public void send(String message, String recipient) {
            System.out.println("[PUSH] Sending to " + recipient + ": " + message);
        }
    }
    
    static class NotificationSender {
        private NotificationStrategy strategy;
        
        public NotificationSender(NotificationStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void setStrategy(NotificationStrategy strategy) {
            this.strategy = strategy;
        }
        
        public void notifyUser(String message, String recipient) {
            strategy.send(message, recipient);
        }
    }
    
    public static void main(String[] args) {
        String message = "Hello! Your order is confirmed.";
        String recipient = "user@example.com";
        
        NotificationSender sender = new NotificationSender(new EmailNotification());
        sender.notifyUser(message, recipient);
        
        sender.setStrategy(new SmsNotification());
        sender.notifyUser(message, "+1234567890");
        
        sender.setStrategy(new PushNotification());
        sender.notifyUser(message, "user_device_id");
    }
}
