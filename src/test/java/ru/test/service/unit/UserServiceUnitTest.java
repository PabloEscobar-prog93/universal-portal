package ru.test.service.unit;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.test.dao.JdbcUserDao;
import ru.test.model.User;
import ru.test.service.UserService;

import java.util.List;
import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class UserServiceUnitTest {

    @Mock
    private JdbcUserDao jdbcUserDao;

    @InjectMocks
    private UserService userService;

    void firstTest() {
//        new UserService(new ArrayListUserDaoTest()); UNIT
//        new UserService(new JdbcUserDao()); Integration
    }

    @Test
    void secondTest() throws InterruptedException {
//        final var uuid = UUID.randomUUID();
//        final var uuid2 = UUID.randomUUID();
//        final var userDao = Mockito.mock(JdbcUserDao.class);
//        final var user = User.builder()
//                .id(uuid)
//                .avatar("avatar")
//                .password("password")
//                .username("username")
//                .email("email")
//                .build();
//        final var user2 = User.builder()
//                .id(uuid2)
//                .avatar("avatar")
//                .password("password")
//                .username("username")
//                .email("email")
//                .build();
//
//        Mockito.when(userDao.findById(Mockito.any()))
//                .thenReturn(user)
//                .thenReturn(user2);
//
//        final var userService = new UserService(userDao);
//
//        Assertions.assertEquals(user, userService.findById(uuid));
//        Assertions.assertEquals(user2, userService.findById(uuid));
    }

    @Test
    void test3() throws InterruptedException {
        final var uuid = UUID.randomUUID();
        final var uuid2 = UUID.randomUUID();
        final var user = User.builder()
                .id(uuid)
                .avatar("avatar")
                .password("password")
                .username("username")
                .email("email")
                .build();
        final var user2 = User.builder()
                .id(uuid2)
                .avatar("avatar")
                .password("password")
                .username("username")
                .email("email")
                .build();

        Mockito.when(userService.findAll()).thenReturn(List.of(user, user2));

        final var users = userService.findAll();

        Assertions.assertEquals(2, users.size());
        Assertions.assertTrue(users.contains(user));
        Assertions.assertTrue(users.contains(user2));
    }
}
