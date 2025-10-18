package ru.test.dao;

import org.postgresql.util.PGmoney;
import ru.test.model.Game;
import ru.test.model.User;
import ru.test.util.ConnectionPoolUtil;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import static ru.test.model.Game.*;

public class JdbcGameDao implements Dao<Game, Integer> {

    private static final String CREATE_TABLE_SQL = """
            CREATE TABLE IF NOT EXIST games (
            id SERIAL PRIMARY KEY,
            user_id UUID,
            title VARCHAR(255) NOT NULL UNIQUE,
            description VARCHAR(255) NOT NULL,
            avatar VARCHAR(255),
            genre VARCHAR(255) NOT NULL,
            path VARCHAR(255) NOT NULL,
            date DATE NOT NULL,
            money MONEY,
            link URL);""";
    private static final String DROP_TABLE_SQL = """
            DROP TABLE IF EXISTS games;
            """;
    private static final String INSERT_GAMES = """
            INSERT INTO games (user_id, title, description, avatar, genre, path, date, money, link)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);
            """;
    private static final String SELECT_GAME_BY_ID = """
            SELECT * 
            FROM games 
            WHERE id = ?;
            """;
    private static final String SELECT_ALL_GAMES = """
            SELECT *
            FROM games
            """;
    private static final String SELECT_GAME_BY_TITLE = """
            SELECT * 
            FROM games 
            WHERE title = ?;
            """;
    private static final String SELECT_GAME_BY_GENRE = """
            SELECT * 
            FROM games 
            WHERE genre = ?;
            """;
    private static final String SELECT_GAME_BY_MONEY = """
            SELECT * 
            FROM games 
            WHERE money = ?;
            """;
    private static final String DELETE_GAME_SQL = """
            DELETE FROM games
            WHERE id = ?
            """;
    private static final String UPDATE_GAME_SQL = """
            UPDATE games
            SET user_id= ?, title = ?, description = ?, avatar = ?, genre = ?, path = ?, date = ?, money = ?, link = ?
            WHERE id = ?
            """;


    @Override
    public Game findById(Integer id) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(SELECT_GAME_BY_ID)) {
            prepareStatement.setInt(1, id);
            final var resultSet = prepareStatement.executeQuery();
            resultSet.next();
        return Game.builder()
                .id(resultSet.getInt("id"))
                .userId((UUID) resultSet.getObject("user_id"))
                .title(resultSet.getString("title"))
                .description(resultSet.getString("description"))
                .avatar(resultSet.getString("avatar"))
                .genre(resultSet.getString("genre"))
                .path(resultSet.getString("path"))
                .date(resultSet.getDate("date"))
                .money((PGmoney) resultSet.getObject("money"))
                .link(resultSet.getURL("url"))
                .build();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionPoolUtil.pullBackConnection(connection);
        }
    }

    @Override
    public Game findByName(String string) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(SELECT_GAME_BY_TITLE)) {
            final var resultSet = prepareStatement.executeQuery();
            resultSet.next();
            return  Game.builder()
                    .id(resultSet.getInt("id"))
                    .userId((UUID) resultSet.getObject("user_id"))
                    .title(resultSet.getString("title"))
                    .description(resultSet.getString("description"))
                    .avatar(resultSet.getString("avatar"))
                    .genre(resultSet.getString("genre"))
                    .path(resultSet.getString("path"))
                    .date(resultSet.getDate("date"))
                    .money((PGmoney) resultSet.getObject("money"))
                    .link(resultSet.getURL("url"))
                    .build();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Game> findAll() throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(SELECT_ALL_GAMES)) {
            final var resultSet = prepareStatement.executeQuery();
            final var games = new ArrayList<Game>();
            while (resultSet.next()) {
                games.add(Game.builder()
                        .id(resultSet.getInt("id"))
                        .userId((UUID) resultSet.getObject("user_id"))
                        .title(resultSet.getString("title"))
                        .description(resultSet.getString("description"))
                        .avatar(resultSet.getString("avatar"))
                        .genre(resultSet.getString("genre"))
                        .path(resultSet.getString("path"))
                        .date(resultSet.getDate("date"))
                        .money((PGmoney) resultSet.getObject("money"))
                        .link(resultSet.getURL("url"))
                        .build());
            }
            return games;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void save(Game object) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();

    }

    @Override
    public void delete(Integer id) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();

    }

    @Override
    public void update(Game object) throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();

    }

    @Override
    public void createTable() throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(CREATE_TABLE_SQL)) {
            prepareStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void dropTable() throws InterruptedException {
        final var connection = ConnectionPoolUtil.getConnection();
        try (final var prepareStatement = connection.prepareStatement(DROP_TABLE_SQL)) {
            prepareStatement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
