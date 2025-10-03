package com.example.backend2.controller;

import com.example.backend2.model.Capital;
import com.example.backend2.service.ICapitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/capitals")
class CapitalAPIController {

    @Autowired
    private ICapitalService capitalService;

    @GetMapping
    public Iterable<Capital> getAllCapitals() {
        return capitalService.findAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Capital> getCapitalById(@PathVariable Long id) {
        Optional<Capital> capital = capitalService.findById(id);
        return capital.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping
    public Capital createCapital(@RequestBody Capital capital) {
        return capitalService.save(capital);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Capital> updateCapital(@PathVariable Long id, @RequestBody Capital updatedCapital) {
        return capitalService.findById(id).map(capital -> {
            capital.setName(updatedCapital.getName());
            capital.setCountry(updatedCapital.getCountry());
            capital.setArea(updatedCapital.getArea());
            capital.setPopulation(updatedCapital.getPopulation());
            capital.setGdp(updatedCapital.getGdp());
            capital.setDescription(updatedCapital.getDescription());
            return ResponseEntity.ok(capitalService.save(capital));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCapital(@PathVariable Long id) {
        if (capitalService.findById(id).isPresent()) {
            capitalService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

