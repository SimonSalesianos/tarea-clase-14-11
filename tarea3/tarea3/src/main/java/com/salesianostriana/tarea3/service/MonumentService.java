package com.salesianostriana.tarea3.service;

import com.salesianostriana.tarea3.model.Monument;
import com.salesianostriana.tarea3.repository.MonumentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MonumentService {

    @Autowired
    private MonumentRepository repository;

    public List<Monument> findAll() {
        return repository.findAll();
    }

    public Optional<Monument> findById(Integer id) {
        return repository.findById(id);
    }

    public Monument save(Monument monument) {
        return repository.save(monument);
    }

    public void deleteById(Integer id) {
        repository.deleteById(id);
    }

    public boolean existsById(Integer id) {
        return repository.existsById(id);
    }


}
