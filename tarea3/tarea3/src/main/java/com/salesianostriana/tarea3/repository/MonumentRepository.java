package com.salesianostriana.tarea3.repository;

import com.salesianostriana.tarea3.model.Monument;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonumentRepository extends JpaRepository<Monument, Integer> {
}
