// ===== EXAMPLE 1: DATABASE CONNECTION MANAGER (Double-Checked Locking) =====

import java.sql.*;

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
            System.out.println("Database connection established");
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create database connection", e);
        }
    }
    
    // Thread-safe getInstance with double-checked locking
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
            System.out.println("Query executed: " + sql);
            // Process results...
        } catch (SQLException e) {
            System.err.println("Query execution failed: " + e.getMessage());
        }
    }
    
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed");
            }
        } catch (SQLException e) {
            System.err.println("Failed to close connection: " + e.getMessage());
        }
    }
}

// Usage of DatabaseManager
class DatabaseExample {
    public static void main(String[] args) {
        // Same instance everywhere
        DatabaseManager db1 = DatabaseManager.getInstance();
        DatabaseManager db2 = DatabaseManager.getInstance();
        
        System.out.println("Same instance? " + (db1 == db2)); // true
        System.out.println("Instance hashCode: " + db1.hashCode());
        
        db1.executeQuery("SELECT * FROM users");
        db2.executeQuery("SELECT * FROM products");
        
        // Cleanup
        db1.closeConnection();
    }
}

// ===== EXAMPLE 2: LOGGER SINGLETON (Enum Implementation) =====

import java.io.*;
import java.time.LocalDateTime;

// Thread-safe enum singleton
public enum Logger {
    INSTANCE;
    
    private final String logFile = "application.log";
    
    public void log(LogLevel level, String message) {
        String timestamp = LocalDateTime.now().toString();
        String logEntry = String.format("[%s] %s: %s", timestamp, level, message);
        
        System.out.println(logEntry);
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
    
    public void warn(String message) {
        log(LogLevel.WARN, message);
    }
}

enum LogLevel {
    INFO, ERROR, DEBUG, WARN
}

// Usage of Logger
class LoggerExample {
    public static void main(String[] args) {
        Logger logger = Logger.INSTANCE;
        
        logger.info("Application started");
        logger.error("Something went wrong");
        logger.debug("Debug information");
        logger.warn("This is a warning");
        
        // Same instance everywhere
        Logger anotherLogger = Logger.INSTANCE;
        System.out.println("Same logger? " + (logger == anotherLogger)); // true
        
        anotherLogger.info("Message from another reference");
    }
}

// ===== EXAMPLE 3: CONFIGURATION MANAGER (Lazy Initialization) =====

import java.util.Properties;

public class ConfigurationManager {
    private static ConfigurationManager instance;
    private Properties config;
    
    private ConfigurationManager() {
        config = new Properties();
        loadConfiguration();
    }
    
    // Synchronized lazy initialization
    public static synchronized ConfigurationManager getInstance() {
        if (instance == null) {
            instance = new ConfigurationManager();
        }
        return instance;
    }
    
    private void loadConfiguration() {
        System.out.println("Loading configuration...");
        // Load from file, environment variables, etc.
        config.setProperty("app.name", "MyApplication");
        config.setProperty("app.version", "1.0.0");
        config.setProperty("database.url", "jdbc:mysql://localhost:3306/mydb");
        config.setProperty("max.connections", "10");
        config.setProperty("debug.mode", "false");
        config.setProperty("timeout", "30000");
        config.setProperty("retry.attempts", "3");
    }
    
    public String getProperty(String key) {
        return config.getProperty(key);
    }
    
    public String getProperty(String key, String defaultValue) {
        return config.getProperty(key, defaultValue);
    }
    
    public void setProperty(String key, String value) {
        config.setProperty(key, value);
        System.out.println("Property set: " + key + " = " + value);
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
    
    public void printAllProperties() {
        System.out.println("=== Current Configuration ===");
        config.forEach((key, value) -> 
            System.out.println(key + " = " + value));
    }
}

// Usage of ConfigurationManager
class ConfigExample {
    public static void main(String[] args) {
        ConfigurationManager config = ConfigurationManager.getInstance();
        
        System.out.println("App Name: " + config.getProperty("app.name"));
        System.out.println("App Version: " + config.getProperty("app.version"));
        System.out.println("Max Connections: " + config.getIntProperty("max.connections", 5));
        System.out.println("Debug Mode: " + config.getBooleanProperty("debug.mode", true));
        System.out.println("Timeout: " + config.getIntProperty("timeout", 10000));
        
        // Modify configuration
        config.setProperty("debug.mode", "true");
        config.setProperty("new.feature.enabled", "true");
        
        // Same instance everywhere
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        System.out.println("Same config? " + (config == config2)); // true
        
        System.out.println("Debug Mode (updated): " + 
            config2.getBooleanProperty("debug.mode", false));
        
        config2.printAllProperties();
    }
}

// ===== EXAMPLE 4: GAME SETTINGS MANAGER (Bill Pugh Singleton) =====

public class GameSettings {
    
    private GameSettings() {
        // Initialize default settings
        loadDefaults();
    }
    
    // Bill Pugh Singleton - Inner class holds the singleton instance
    // Thread-safe without synchronization overhead
    private static class SingletonHelper {
        private static final GameSettings INSTANCE = new GameSettings();
    }
    
    public static GameSettings getInstance() {
        return SingletonHelper.INSTANCE;
    }
    
    // Game settings fields
    private int volume = 50;
    private int brightness = 75;
    private String difficulty = "Normal";
    private boolean soundEnabled = true;
    private String playerName = "Player";
    private String theme = "Dark";
    private boolean autoSave = true;
    private int maxPlayers = 4;
    
    private void loadDefaults() {
        System.out.println("Loading default game settings...");
    }
    
    // Volume settings
    public int getVolume() { 
        return volume; 
    }
    
    public void setVolume(int volume) { 
        this.volume = Math.max(0, Math.min(100, volume));
        System.out.println("Volume set to: " + this.volume);
    }
    
    // Brightness settings
    public int getBrightness() { 
        return brightness; 
    }
    
    public void setBrightness(int brightness) { 
        this.brightness = Math.max(0, Math.min(100, brightness));
        System.out.println("Brightness set to: " + this.brightness);
    }
    
    // Difficulty settings
    public String getDifficulty() { 
        return difficulty; 
    }
    
    public void setDifficulty(String difficulty) { 
        this.difficulty = difficulty;
        System.out.println("Difficulty set to: " + difficulty);
    }
    
    // Sound settings
    public boolean isSoundEnabled() { 
        return soundEnabled; 
    }
    
    public void setSoundEnabled(boolean soundEnabled) { 
        this.soundEnabled = soundEnabled;
        System.out.println("Sound " + (soundEnabled ? "enabled" : "disabled"));
    }
    
    // Player settings
    public String getPlayerName() { 
        return playerName; 
    }
    
    public void setPlayerName(String playerName) { 
        this.playerName = playerName;
        System.out.println("Player name set to: " + playerName);
    }
    
    // Theme settings
    public String getTheme() { 
        return theme; 
    }
    
    public void setTheme(String theme) { 
        this.theme = theme;
        System.out.println("Theme set to: " + theme);
    }
    
    // Auto-save settings
    public boolean isAutoSave() { 
        return autoSave; 
    }
    
    public void setAutoSave(boolean autoSave) { 
        this.autoSave = autoSave;
        System.out.println("Auto-save " + (autoSave ? "enabled" : "disabled"));
    }
    
    // Max players settings
    public int getMaxPlayers() { 
        return maxPlayers; 
    }
    
    public void setMaxPlayers(int maxPlayers) { 
        this.maxPlayers = Math.max(1, Math.min(8, maxPlayers));
        System.out.println("Max players set to: " + this.maxPlayers);
    }
    
    public void saveSettings() {
        System.out.println("\n=== GAME SETTINGS SAVED ===");
        System.out.println("Player: " + playerName);
        System.out.println("Volume: " + volume + "%");
        System.out.println("Brightness: " + brightness + "%");
        System.out.println("Difficulty: " + difficulty);
        System.out.println("Sound: " + (soundEnabled ? "On" : "Off"));
        System.out.println("Theme: " + theme);
        System.out.println("Auto-save: " + (autoSave ? "On" : "Off"));
        System.out.println("Max Players: " + maxPlayers);
        System.out.println("===========================\n");
    }
    
    public void resetToDefaults() {
        volume = 50;
        brightness = 75;
        difficulty = "Normal";
        soundEnabled = true;
        playerName = "Player";
        theme = "Dark";
        autoSave = true;
        maxPlayers = 4;
        System.out.println("Settings reset to defaults");
    }
}

// Usage of GameSettings
class GameExample {
    public static void main(String[] args) {
        GameSettings settings = GameSettings.getInstance();
        
        // Initial settings
        settings.saveSettings();
        
        // Modify settings
        settings.setPlayerName("John");
        settings.setVolume(80);
        settings.setDifficulty("Hard");
        settings.setBrightness(60);
        settings.setTheme("Light");
        settings.setAutoSave(false);
        settings.setMaxPlayers(6);
        
        // Access from another part of the game (simulating different classes)
        GameSettings gameSettings = GameSettings.getInstance();
        System.out.println("Player Name from another reference: " + gameSettings.getPlayerName());
        
        gameSettings.saveSettings();
        
        // Same instance verification
        System.out.println("Same instance? " + (settings == gameSettings)); // true
        System.out.println("Instance hashCode: " + settings.hashCode());
        
        // Reset and save again
        settings.resetToDefaults();
        settings.saveSettings();
    }
}

// ===== EXAMPLE 5: SIMPLE CACHE MANAGER (Eager Initialization) =====

import java.util.HashMap;
import java.util.Map;

public class CacheManager {
    // Eager initialization - instance created at class loading
    private static final CacheManager INSTANCE = new CacheManager();
    private Map<String, Object> cache;
    
    private CacheManager() {
        cache = new HashMap<>();
        System.out.println("Cache Manager initialized");
    }
    
    public static CacheManager getInstance() {
        return INSTANCE;
    }
    
    public void put(String key, Object value) {
        cache.put(key, value);
        System.out.println("Cached: " + key);
    }
    
    public Object get(String key) {
        Object value = cache.get(key);
        System.out.println("Retrieved from cache: " + key + " = " + value);
        return value;
    }
    
    public boolean containsKey(String key) {
        return cache.containsKey(key);
    }
    
    public void remove(String key) {
        Object removed = cache.remove(key);
        System.out.println("Removed from cache: " + key + " = " + removed);
    }
    
    public void clear() {
        cache.clear();
        System.out.println("Cache cleared");
    }
    
    public int size() {
        return cache.size();
    }
    
    public void printCacheStats() {
        System.out.println("Cache size: " + cache.size());
        System.out.println("Cache contents: " + cache.keySet());
    }
}

// Usage of CacheManager
class CacheExample {
    public static void main(String[] args) {
        CacheManager cache = CacheManager.getInstance();
        
        // Store some data
        cache.put("user:123", "John Doe");
        cache.put("product:456", "Laptop");
        cache.put("session:789", "active");
        
        // Retrieve data
        String user = (String) cache.get("user:123");
        String product = (String) cache.get("product:456");
        
        cache.printCacheStats();
        
        // Same instance verification
        CacheManager anotherCache = CacheManager.getInstance();
        System.out.println("Same cache? " + (cache == anotherCache)); // true
        
        // Use the other reference
        anotherCache.put("config:theme", "dark");
        cache.printCacheStats();
        
        // Cleanup
        cache.remove("session:789");
        cache.printCacheStats();
    }
}