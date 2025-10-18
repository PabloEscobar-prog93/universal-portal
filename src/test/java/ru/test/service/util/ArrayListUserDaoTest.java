package ru.test.service.util;

import ru.test.dao.Dao;
import ru.test.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ArrayListUserDaoTest implements Dao<User, UUID> {

    private final List<User> bd = new ArrayList<>();

    @Override
    public User findById(UUID id) throws InterruptedException {
        return bd.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElseThrow();
    }

    @Override
    public User findByUsername(String string) throws InterruptedException {
        return null;
    }

    @Override
    public List<User> findAll() throws InterruptedException {
        return List.of();
    }

    @Override
    public void save(User object) throws InterruptedException {
        bd.add(object);
    }

    @Override
    public void delete(UUID id) throws InterruptedException {

    }

    @Override
    public void update(User object) throws InterruptedException {

    }

    @Override
    public void createTable() throws InterruptedException {

    }

    @Override
    public void dropTable() throws InterruptedException {
        bd.clear();
    }
}
