package com.example.clase09.service.base;

import java.util.List;

public interface GenericService <T>{
    T create(T t);
    T update(T t);
    T findById(Long id);
    void deleteById(Long id);
    List<T> findAll();
}
