package com.example.backend2.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "capital")
public class Capital {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String country;
    private double area;
    private int population;
    private double gdp;
    private String description;
}
