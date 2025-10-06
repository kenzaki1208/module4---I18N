package org.example.demo_i18n.exercise.service;

import org.example.demo_i18n.exercise.exception.DuplicateEmailException;

import java.util.List;

public interface IGenerateService<T> {
    List<T> findAll();
    void save(T t) throws DuplicateEmailException;
    T findById(Long id);
    void remove(Long id);
}
