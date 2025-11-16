package com.salesianostriana.tarea3.controller;

import com.salesianostriana.tarea3.model.Monument;
import com.salesianostriana.tarea3.service.MonumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/monument")
public class MonumentController {

    @Autowired
    private MonumentService service;

    @GetMapping
    public ResponseEntity<List<Monument>> getAllMonuments() {
        List<Monument> monuments = service.findAll();
        if (monuments.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(monuments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Monument> getMonumentById(@PathVariable Integer id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createMonument(@RequestBody Monument monument) {
        Monument saved = service.save(monument);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMonument(@PathVariable Integer id, @RequestBody Monument monument) {
        if (!service.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        monument.setId(id);
        Monument updated = service.save(monument);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMonument(@PathVariable Integer id) {
        if (!service.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
