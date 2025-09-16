# 👑 Singleton Design Pattern

## 📖 Definition

The Singleton pattern is a **creational design pattern** that ensures a class has only **one instance** and provides a **global access point** to that instance. It restricts the instantiation of a class to a single object and provides a way to access that object from anywhere in the application.

## ✅ Benefits

- **🎯 Single Instance**: Guarantees only one instance exists throughout the application
- **🌍 Global Access**: Provides a global access point to the instance
- **💾 Memory Efficient**: Saves memory by avoiding multiple instances
- **🔄 Lazy Initialization**: Can defer instance creation until first use
- **📊 Shared State**: Maintains shared state across the application
- **🛡️ Controlled Access**: Controls how and when the instance is accessed
- **⚡ Performance**: Avoids expensive object creation overhead

## ❓ What Problems Can We Solve

- **🔄 Multiple Instances**: Preventing creation of multiple instances when only one is needed
- **📊 Shared Resources**: Managing shared resources like database connections, loggers
- **⚙️ Configuration Management**: Centralized configuration settings
- **🖨️ Hardware Access**: Controlling access to hardware resources (printers, drivers)
- **🎮 Game State**: Managing global game state or settings
- **📱 Application Settings**: Storing application-wide settings and preferences

## 🕐 When Can We Use It

- When you need **exactly one instance** of a class
- When you need **global access** to that instance
- When managing **shared resources** (database connections, file systems)
- When implementing **logging systems**
- When creating **configuration managers**
- When managing **caches** or **thread pools**
- When controlling **hardware access** (printers, serial ports)
- When implementing **registry patterns**

⚠️ **Use Sparingly**: Singleton can make code harder to test and can introduce hidden dependencies.

## 🛠️ How Can We Use It

### Implementation Approaches:

1. **🏃‍♂️ Eager Initialization**: Create instance at class loading
2. **😴 Lazy Initialization**: Create instance when first requested
3. **🔒 Thread-Safe**: Handle concurrent access safely
4. **🚀 Double-Checked Locking**: Optimize thread-safe lazy initialization
5. **🎯 Enum Singleton**: Java-specific thread-safe approach

### Basic Structure:
```java
public class Singleton {
    private static Singleton instance;
    
    private Singleton() {} // Private constructor
    
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

## 🧠 Overall Concept

The Singleton pattern is like having a **single key** 🔑 to a **treasure chest** 📦:

```
🏛️ Application
├── 📦 Singleton Instance (Only One)
├── 🚪 Private Constructor (No direct access)
├── 🔑 getInstance() method (Global access point)
└── 🌍 Global access from anywhere
```

**Key Components:**
- **🔒 Private Constructor**: Prevents external instantiation
- **📦 Static Instance**: Holds the single instance
- **🔑 Static Method**: Provides global access point
- **🛡️ Instance Control**: Ensures only one instance exists

## ⚖️ Comparison with Others

| Pattern | Purpose | Instances | Access | Key Difference |
|---------|---------|-----------|--------|----------------|
| 👑 **Singleton** | Single instance globally | **1** | Global static method | **One and only one** instance |
| 🏭 **Factory Method** | Object creation | **Many** | Through factory | Creates **different** objects |
| 🏪 **Abstract Factory** | Family creation | **Many** | Through factory | Creates **families** of objects |
| 🔄 **Prototype** | Object cloning | **Many** | Through cloning | Creates by **copying** |
| 🏗️ **Builder** | Complex construction | **Many** | Through builder | **Step-by-step** construction |

## 💡 Related Examples

### 📊 Database Connection Manager

```java
// Thread-Safe Singleton with Double-Checked Locking
public class DatabaseManager {
    private static volatile DatabaseManager instance;
    private Connection connection;
    
    private DatabaseManager() {
        // Private constructor prevents external instantiation
        try {
            // Initialize database connection
            this.connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mydb", 
                "user", 
                "password"
            );
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create database connection", e);
        }
    }
    
    public static DatabaseManager getInstance() {
        if (instance == null) {
            synchronized (DatabaseManager.class) {
                if (instance == null) {
                    instance = new DatabaseManager();
                }
            }
        }
        return instance;
    }
    
    public Connection getConnection() {
        return connection;
    }
    
    public void executeQuery(String sql) {
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            // Process results...
        } catch (SQLException e) {
            System.err.println("Query execution failed: " + e.getMessage());
        }
    }
}

// Usage
public class DatabaseExample {
    public static void main(String[] args) {
        // Same instance everywhere
        DatabaseManager db1 = DatabaseManager.getInstance();
        DatabaseManager db2 = DatabaseManager.getInstance();
        
        System.out.println("Same instance? " + (db1 == db2)); // true
        
        db1.executeQuery("SELECT * FROM users");
    }
}
```

### 📝 Logger Singleton

```java
// Enum Singleton (Thread-safe by default)
public enum Logger {
    INSTANCE;
    
    private final String logFile = "application.log";
    
    public void log(LogLevel level, String message) {
        String timestamp = java.time.LocalDateTime.now().toString();
        String logEntry = String.format("[%s] %s: %s", timestamp, level, message);
        
        System.out.println(logEntry);
        // Also write to file...
        writeToFile(logEntry);
    }
    
    private void writeToFile(String logEntry) {
        try (FileWriter writer = new FileWriter(logFile, true)) {
            writer.write(logEntry + "\n");
        } catch (IOException e) {
            System.err.println("Failed to write to log file: " + e.getMessage());
        }
    }
    
    public void info(String message) {
        log(LogLevel.INFO, message);
    }
    
    public void error(String message) {
        log(LogLevel.ERROR, message);
    }
    
    public void debug(String message) {
        log(LogLevel.DEBUG, message);
    }
}

enum LogLevel {
    INFO, ERROR, DEBUG, WARN
}

// Usage
public class LoggerExample {
    public static void main(String[] args) {
        Logger logger = Logger.INSTANCE;
        
        logger.info("Application started");
        logger.error("Something went wrong");
        logger.debug("Debug information");
        
        // Same instance everywhere
        Logger anotherLogger = Logger.INSTANCE;
        System.out.println("Same logger? " + (logger == anotherLogger)); // true
    }
}
```

### ⚙️ Configuration Manager

```java
// Lazy Initialization Singleton
public class ConfigurationManager {
    private static ConfigurationManager instance;
    private Properties config;
    
    private ConfigurationManager() {
        config = new Properties();
        loadConfiguration();
    }
    
    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }
    
    private void loadConfiguration() {
        // Load from file, environment variables, etc.
        config.setProperty("app.name", "MyApplication");
        config.setProperty("app.version", "1.0.0");
        config.setProperty("database.url", "jdbc:mysql://localhost:3306/mydb");
        config.setProperty("max.connections", "10");
        config.setProperty("debug.mode", "false");
    }
    
    public String getProperty(String key) {
        return config.getProperty(key);
    }
    
    public String getProperty(String key, String defaultValue) {
        return config.getProperty(key, defaultValue);
    }
    
    public void setProperty(String key, String value) {
        config.setProperty(key, value);
    }
    
    public boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = config.getProperty(key);
        return value != null ? Boolean.parseBoolean(value) : defaultValue;
    }
    
    public int getIntProperty(String key, int defaultValue) {
        String value = config.getProperty(key);
        try {
            return value != null ? Integer.parseInt(value) : defaultValue;
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}

// Usage
public class ConfigExample {
    public static void main(String[] args) {
        ConfigurationManager config = ConfigurationManager.getInstance();
        
        System.out.println("App Name: " + config.getProperty("app.name"));
        System.out.println("App Version: " + config.getProperty("app.version"));
        System.out.println("Max Connections: " + config.getIntProperty("max.connections", 5));
        System.out.println("Debug Mode: " + config.getBooleanProperty("debug.mode", true));
        
        // Same instance everywhere
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        System.out.println("Same config? " + (config == config2)); // true
    }
}
```

### 🎮 Game Settings Manager

```java
// Bill Pugh Singleton (Thread-safe without synchronization)
public class GameSettings {
    
    private GameSettings() {
        // Initialize default settings
        loadDefaults();
    }
    
    // Inner class holds the singleton instance
    private static class SingletonHelper {
        private static final GameSettings INSTANCE = new GameSettings();
    }
    
    public static GameSettings getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    // Game settings
    private int volume = 50;
    private int brightness = 75;
    private String difficulty = "Normal";
    private boolean soundEnabled = true;
    private String playerName = "Player";
    
    private void loadDefaults() {
        System.out.println("Loading default game settings...");
    }
    
    // Getters and setters
    public int getVolume() { return volume; }
    public void setVolume(int volume) { this.volume = Math.max(0, Math.min(100, volume)); }
    
    public int getBrightness() { return brightness; }
    public void setBrightness(int brightness) { this.brightness = Math.max(0, Math.min(100, brightness)); }
    
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    
    public boolean isSoundEnabled() { return soundEnabled; }
    public void setSoundEnabled(boolean soundEnabled) { this.soundEnabled = soundEnabled; }
    
    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }
    
    public void saveSettings() {
        System.out.println("Settings saved!");
        System.out.println("Volume: " + volume);
        System.out.println("Brightness: " + brightness);
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Sound: " + (soundEnabled ? "On" : "Off"));
        System.out.println("Player: " + playerName);
    }
}

// Usage
public class GameExample {
    public static void main(String[] args) {
        GameSettings settings = GameSettings.getInstance();
        
        // Modify settings
        settings.setPlayerName("John");
        settings.setVolume(80);
        settings.setDifficulty("Hard");
        settings.setBrightness(60);
        
        // Access from another part of the game
        GameSettings gameSettings = GameSettings.getInstance();
        System.out.println("Player Name: " + gameSettings.getPlayerName());
        
        gameSettings.saveSettings();
        
        // Same instance verification
        System.out.println("Same instance? " + (settings == gameSettings)); // true
    }
}
```

## ⚠️ Common Pitfalls

- **🧪 Testing Issues**: Hard to mock and unit test
- **🔗 Hidden Dependencies**: Creates tight coupling
- **🧵 Thread Safety**: Need to handle concurrent access
- **📦 Memory Leaks**: Instance lives for application lifetime
- **🔄 Inheritance Problems**: Difficult to extend
- **🌍 Global State**: Can make debugging harder

## 🎯 Best Practices

- **✅ Use sparingly** - only when truly needed
- **🧵 Consider thread safety** for multi-threaded applications
- **🧪 Design for testability** - provide ways to inject dependencies
- **🔄 Consider alternatives** like dependency injection
- **📝 Document usage** clearly in your code
- **⚡ Use enum singleton** for simple cases in Java

## 🎯 Key Takeaways

- **👑 Singleton** = One instance, global access
- **✅ Use when** = Need exactly one instance of a class
- **🎯 Benefits** = Memory efficient, controlled access, shared state
- **⚠️ Be careful** = Can make testing harder and create tight coupling
- **🧵 Thread safety** is crucial in multi-threaded environments
- **🎮 Great for** = Loggers, configs, database managers, caches

---
*Rule them all with one instance! 👑✨*