package com.salesianostriana.tarea3.service;

import com.salesianostriana.tarea3.error.MonumentoNotFoundException;
import com.salesianostriana.tarea3.model.CrearMonumentoCmd;
import com.salesianostriana.tarea3.model.Monument;
import com.salesianostriana.tarea3.repository.MonumentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MonumentService {

    private final MonumentRepository monumentRepository;

    public List<Monument> getAll(){
        List<Monument> result= monumentRepository.findAll();

        return result;

    }

    public Monument getById(Long id) {
        return monumentRepository.findById(id)
                .orElseThrow(() -> new MonumentoNotFoundException(id));
    }

    public Monument save(CrearMonumentoCmd cmd) {

        if (!StringUtils.hasText(cmd.nombre())) {
            throw new IllegalArgumentException("Error al crear un monumento");
        }

        return monumentRepository.save(cmd.toEntity());
    }

    public Monument edit(CrearMonumentoCmd cmd, Long id) {
        return monumentRepository.findById(id)
                .map(monument -> {
                    monument.setIsoCode(cmd.isoCode());
                    monument.setPais(cmd.pais());
                    monument.setNombre(cmd.nombre());
                    monument.setDescripcion(cmd.descripcion());
                    monument.setLocalizacion(cmd.localizacion());
                    monument.setUrl(cmd.descripcion());

                    return monumentRepository.save(monument);
                })
                .orElseThrow(() -> new RuntimeException());
    }

    public void delete(Monument monument) {
        deleteById(monument.getId());
    }

    public void deleteById(Long id) {
        monumentRepository.deleteById(id);
    }




}
