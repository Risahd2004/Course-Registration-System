package com.crs.dao;

import java.util.List;
import java.util.Optional;

/**
 * Generic DAO interface — Abstraction + Polymorphism
 */
public interface GenericDAO<T, ID> {
    T save(T entity);
    T update(T entity);
    void delete(T entity);
    Optional<T> findById(ID id);
    List<T> findAll();
}
