package ru.test.util;

import java.io.IOException;
import java.util.Properties;

public final class PropertiesUtil {

    private static final Properties PROPERTIES = new Properties();

    public static final String BD_USERNAME_KEY = "db.username";

    public static final String BD_PASSWORD_KEY = "db.password";

    public static final String BD_URL_KEY = "db.url";

    public static final String BD_CONNECTION_POOL_SIZE_KEY = "db.connection.pool.size";

    public static final String BD_CONNECTION_POOL_SIZE_DEFAULT_VALUE = "5";

    static {
        try {
            final var resourceAsStream = PropertiesUtil.class.getClassLoader()
                    .getResourceAsStream("application.properties");
            PROPERTIES.load(resourceAsStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    private PropertiesUtil() {
        // NOOP
    }

    public static String get(final String key) {
        return PROPERTIES.getProperty(key);
    }

    public static String getOrElse(final String key, final String defaultValue) {
        return PROPERTIES.getProperty(key, defaultValue);
    }
}
