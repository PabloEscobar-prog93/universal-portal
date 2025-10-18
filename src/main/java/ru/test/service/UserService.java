package ru.test.service;

import lombok.RequiredArgsConstructor;
import ru.test.dao.Dao;
import ru.test.model.User;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
public class UserService implements Service<User, UUID> {

    private final Dao<User, UUID> userDao;

    @Override
    public User findById(final UUID id) throws InterruptedException {
        return userDao.findById(id);
    }

    @Override
    public User findByUsername(final String username) throws InterruptedException {
        return userDao.findByUsername(username);
    }

    @Override
    public List<User> findAll() throws InterruptedException {
        return userDao.findAll();
    }

    @Override
    public void save(final User user) throws InterruptedException {
        userDao.save(user);
    }

    @Override
    public void delete(final UUID id) throws InterruptedException {
        userDao.delete(id);
    }

    @Override
    public void update(final User user) throws InterruptedException {
        userDao.update(user);
    }

    @Override
    public void createTable() throws InterruptedException {
        userDao.createTable();
    }

    @Override
    public void dropTable() throws InterruptedException {
        userDao.dropTable();
    }
}
