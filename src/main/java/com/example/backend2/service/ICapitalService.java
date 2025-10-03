package com.example.backend2.service;

import com.example.backend2.model.Capital;

import java.util.Optional;

public interface ICapitalService {
    Capital save(Capital capital);

    Iterable<Capital> findAll();

    void delete(Long id);

    Optional<Capital> findById(Long id);
}
