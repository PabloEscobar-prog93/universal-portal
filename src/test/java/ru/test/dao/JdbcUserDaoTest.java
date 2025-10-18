package ru.test.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.test.dao.JdbcUserDao;
import ru.test.model.User;



import java.io.IOException;
import java.sql.SQLException;
import java.util.UUID;


public class JdbcUserDaoTest {
    private final JdbcUserDao userDao = new JdbcUserDao();
    private final User USER = new User( UUID.randomUUID(),"zamorozka", "public@email.ru","qwe123","test" );
    public JdbcUserDaoTest() throws SQLException, IOException {
    }
    @BeforeEach
    void setUp() throws  InterruptedException {
        userDao.dropTable();
        userDao.createTable();
    }

    @Test
    @DisplayName("Проверка получения всех пользователей")
    void getAllUsersTest() {

    }
}
