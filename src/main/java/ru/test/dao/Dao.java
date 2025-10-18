package ru.test.dao;

import java.util.List;

public interface Dao <T, I> {

     T findById(I id) throws InterruptedException;

     T findByName(String string) throws InterruptedException;

     List<T> findAll() throws InterruptedException;

     void save(T object) throws InterruptedException;

     void delete(I id) throws InterruptedException;

     void update(T object) throws InterruptedException;

     void createTable() throws InterruptedException;

     void dropTable() throws InterruptedException;
}
