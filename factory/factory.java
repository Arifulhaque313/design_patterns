// Product Interface
public interface Notifier {
    void send(String message);
}

// Concrete Products
public class EmailNotifier implements Notifier {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

public class SmsNotifier implements Notifier {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

// Factory
public class NotifierFactory {
    public static Notifier createNotifier(String type) {
        switch(type.toLowerCase()) {
            case "email": return new EmailNotifier();
            case "sms": return new SmsNotifier();
            default: throw new IllegalArgumentException("Unknown notifier type");
        }
    }
}

// Usage
public class Main {
    public static void main(String[] args) {
        Notifier notifier = NotifierFactory.createNotifier("email");
        notifier.send("Hello Factory Pattern!");
    }
}