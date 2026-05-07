package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private static final Properties prop = new Properties();

    static {
        String env = System.getProperty("env");

        if (env == null || env.isEmpty()) {
            env = "qa";
        }

        String fileName = "config-" + env + ".properties";

        try (InputStream is = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream("resources/" + fileName)) {

            if (is == null) {
                throw new RuntimeException("❌ Config file not found: " + fileName);
            }

            prop.load(is);
            System.out.println("✅ Loaded config: " + fileName);

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to load config for env: " + env, e);
        }
    }

    public static String get(String key) {
        String value = prop.getProperty(key);

        if (value == null) {
            throw new RuntimeException("❌ Key not found in config: " + key);
        }

        return value.trim();
    }
}