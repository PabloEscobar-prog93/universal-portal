package ru.test.dao;

import ru.test.model.User;
import ru.test.util.ConnectionPoolUtil;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class JdbcUserDao implements Dao<User, UUID> {

    private static final String CREATE_TABLE = """
            CREATE TABLE IF NOT EXISTS users (
            id UUID PRIMARY KEY,
            username VARCHAR(255) NOT NULL UNIQUE,
            email VARCHAR(255) NOT NULL UNIQUE,
            password VARCHAR(255) NOT NULL,
            avatar VARCHAR(255));
            """;
    private static final String DROP_TABLE = """
            DROP TABLE IF EXISTS users;
            """;
    private static final String INSERT_USER = """
            INSERT INTO users (username, email, password, avatar)
            VALUES (?, ?, ?, ?);
            """;
    private static final String SELECT_USER_BY_UUID = """
            SELECT * 
            FROM users 
            WHERE id = ?;
            """;
    private static final String SELECT_USER_BY_USERNAME = """
            SELECT * 
            FROM users 
            WHERE username = ?;
            """;
    private static final String SELECT_ALL_USERS = """
            SELECT *
            FROM users
            """;
    private static final String DELETE_USER_SQL = """
            DELETE FROM users
            WHERE id = ?
            """;
    private static final String UPDATE_USER_SQL = """
            UPDATE users
            SET name = ?, email = ?, password = ?, avatar = ?
            WHERE id = ?
            """;

    public JdbcUserDao() {
        // NOPE!
    }

    @Override
    public User findById(UUID id) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();

        try (final var prepareStatement = connection.prepareStatement(SELECT_USER_BY_UUID)) {
            prepareStatement.setObject(1, id);
            final var resultSet = prepareStatement.executeQuery();
            resultSet.next();
            return User.builder()
                    .id((UUID) resultSet.getObject("id"))
                    .username(resultSet.getString("username"))
                    .email(resultSet.getString("email"))
                    .password(resultSet.getString("password"))
                    .avatar(resultSet.getString("avatar"))
                    .build();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionPoolUtil.pullBackConnection(connection);
        }
    }

    @Override
    public User findByName(String string) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(SELECT_USER_BY_USERNAME)) {
            final var resultSet = prepareStatement.executeQuery();
            resultSet.next();
            return new User(
                    (UUID) resultSet.getObject("id"),
                    resultSet.getString("username"),
                    resultSet.getString("email"),
                    resultSet.getString("password"),
                    resultSet.getString("avatar")
            );

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<User> findAll() throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(SELECT_ALL_USERS)) {
            final var resultSet = prepareStatement.executeQuery();
            final var users = new ArrayList<User>();
            while (resultSet.next()) {
                users.add(new User((UUID) resultSet.getObject("id"),
                        resultSet.getString("username"),
                        resultSet.getString("email"),
                        resultSet.getString("password"),
                        resultSet.getString("avatar")));
            }
            return users;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void save(User user) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(INSERT_USER)) {
            prepareStatement.setObject(1, user.getId());
            prepareStatement.setString(2, user.getUsername());
            prepareStatement.setString(3, user.getEmail());
            prepareStatement.setString(4, user.getPassword());
            prepareStatement.setString(5, user.getAvatar());
            prepareStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(UUID id) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(DELETE_USER_SQL)) {
            prepareStatement.setObject(1, id);
            prepareStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void update(User user) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(UPDATE_USER_SQL)) {
            prepareStatement.setObject(1, user.getId());
            prepareStatement.setString(2, user.getUsername());
            prepareStatement.setString(3, user.getEmail());
            prepareStatement.setString(4, user.getPassword());
            prepareStatement.setString(5, user.getAvatar());
            prepareStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createTable() throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(CREATE_TABLE)) {
            prepareStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void dropTable() throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(DROP_TABLE)) {
            prepareStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

