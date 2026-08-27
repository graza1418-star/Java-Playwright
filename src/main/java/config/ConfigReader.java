package config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

public class ConfigReader {

    private static final Properties props = new Properties();
    private static final String env;

    static {
        env = System.getProperty("env",
                System.getenv().getOrDefault("TEST_ENV", "qa"));
        String file = "src/test/resources/" + env + ".properties";
        try (InputStream in = Files.newInputStream(Paths.get(file))) {
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Cannot load config file: " + file, e);
        }
    }

    private ConfigReader() { }

    public static String get(String key) { return props.getProperty(key); }
    public static String getEnv() { return env; }
    public static int getInt(String key) { return Integer.parseInt(get(key)); }
    public static boolean getBoolean(String key) { return Boolean.parseBoolean(get(key)); }
}
