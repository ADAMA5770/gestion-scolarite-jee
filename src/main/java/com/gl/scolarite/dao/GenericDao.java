package com.gl.scolarite.dao;

import java.util.List;

public interface GenericDao<T> {

    T save(T entity);

    T findById(Long id);

    List<T> findAll();

    T update(T entity);

    void delete(T entity);
}
