package com.project.spring_boot.dao;

import java.util.List;

public interface DAO<T> {
    T create(T t);
    T findById(Long id);
    List<T> findAll();
    T update(Long id,T t);
    void delete(Long id);
}
