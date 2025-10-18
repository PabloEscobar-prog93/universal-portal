package ru.test.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayDeque;
import java.util.Deque;

public final class ConnectionPoolUtil {

    private static final Deque<Connection> POOL_CONNECTION = new ArrayDeque<>();

    static {
        try {
            final var connectionPoolSizeStr = PropertiesUtil.getOrElse(
                    PropertiesUtil.BD_CONNECTION_POOL_SIZE_KEY,
                    PropertiesUtil.BD_CONNECTION_POOL_SIZE_DEFAULT_VALUE
            );
            initPool(Integer.parseInt(connectionPoolSizeStr));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private ConnectionPoolUtil() {

    }

    public static Connection getConnection() throws InterruptedException {
        while (POOL_CONNECTION.isEmpty()) {
            Thread.sleep(5_000);
        }

        return POOL_CONNECTION.pollFirst();
    }

    public static void pullBackConnection(final Connection connection) {
        POOL_CONNECTION.addLast(connection);
    }

    private static void initPool(final int countPool) throws SQLException {
        final var username = PropertiesUtil.get(PropertiesUtil.BD_USERNAME_KEY);
        final var password = PropertiesUtil.get(PropertiesUtil.BD_PASSWORD_KEY);
        final var url = PropertiesUtil.get(PropertiesUtil.BD_URL_KEY);

        for (int i = 0; i < countPool; i++) {
            POOL_CONNECTION.addLast(DriverManager.getConnection(url, username, password));
        }
    }
}
