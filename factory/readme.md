# 🏭 Factory Design Pattern

## 📖 Definition

The Factory pattern is a **creational design pattern** that **provides a way to create objects** without specifying the exact class. It allows the client to request an object from a factory instead of instantiating it directly.

## ✅ Benefits

* **🎯 Encapsulation**: Centralizes object creation logic
* **🌍 Decoupling**: Client depends on interface/abstract class, not concrete class
* **🔄 Flexibility**: Add new products without changing client code
* **💾 Reusability**: Factory can be reused for multiple clients
* **🛡️ Controlled Creation**: Ensures proper instantiation and configuration

## ❓ What Problems Can We Solve

* **🔄 Multiple Object Types**: Creating objects based on input or conditions
* **⚙️ Complex Construction**: Centralizing complex creation logic
* **🧩 Product Families**: Ensuring consistency among related objects
* **📊 Maintainable Code**: Avoid scattered `new` keywords throughout codebase

## 🕐 When Can We Use It

* When client code should **not depend on concrete classes**
* When **object creation is complex or conditional**
* When you want to **add new types easily**
* When creating **products that follow the same interface**

## 🛠️ How Can We Use It

### Basic Steps:

1. Define a **product interface**
2. Implement **concrete products**
3. Create a **factory class** that returns product instances based on input
4. Use factory in client code instead of `new`

### Java Example

```java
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
```

### PHP Example

```php
<?php
interface Notifier {
    public function send(string $message);
}

class EmailNotifier implements Notifier {
    public function send(string $message) {
        echo "Email: $message\n";
    }
}

class SmsNotifier implements Notifier {
    public function send(string $message) {
        echo "SMS: $message\n";
    }
}

class NotifierFactory {
    public static function create(string $type): Notifier {
        switch(strtolower($type)) {
            case 'email': return new EmailNotifier();
            case 'sms': return new SmsNotifier();
            default: throw new Exception('Unknown notifier type');
        }
    }
}

// Usage
$notifier = NotifierFactory::create('email');
$notifier->send('Hello Factory Pattern!');
```

## 🧠 Overall Concept

Think of a **coffee shop** ☕:

* Customer orders **Coffee** (interface)
* Barista (factory) prepares **Espresso**, **Latte**, or **Cappuccino** (concrete products)
* Customer doesn’t care how each drink is made, just that they get a Coffee

**Key Components:**

* **🏷️ Interface**: Defines product behavior
* **📦 Concrete Products**: Implement interface
* **🏭 Factory**: Creates product instances
* **🌍 Client**: Uses factory instead of `new`

## ⚖️ Comparison with Others

| Pattern             | Purpose                   | Instances | Access          | Key Difference                          |
| ------------------- | ------------------------- | --------- | --------------- | --------------------------------------- |
| 🏭 Factory          | Object creation           | Many      | Through factory | Hides instantiation details             |
| 🏪 Abstract Factory | Family creation           | Many      | Through factory | Creates related products together       |
| 🔄 Prototype        | Object cloning            | Many      | By cloning      | Creates copies instead of new instances |
| 🏗️ Builder         | Step-by-step construction | Many      | Through builder | Focuses on construction process         |

## 💡 Related Examples

### PHP Notification Factory

```php
$notifier = NotifierFactory::create('sms');
$notifier->send('This is an SMS notification');
```

### Java Notification Factory

```java
Notifier notifier = NotifierFactory.createNotifier("sms");
notifier.send("This is an SMS notification");
```

---

*Factory Pattern helps centralize object creation, reduce coupling, and make adding new products easy! 🏭✨*
