package com.example.backend2.repository;

import com.example.backend2.model.Capital;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICapitalRepository extends JpaRepository<Capital, Long> {
}
