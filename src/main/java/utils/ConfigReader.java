package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        try (InputStream input =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream("local.properties")) {

            if (input == null) {
                throw new RuntimeException("local.properties not found");
            }
            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load local.properties", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
