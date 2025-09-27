package com.example.gestion_medica.services;

import com.example.gestion_medica.entites.Especialidad;
import java.util.List;
import java.util.Optional;

public interface EspecialidadService {
    List<Especialidad> findAll();
    Optional<Especialidad> findById(Integer id);
    Especialidad save(Especialidad especialidad);
    void deleteById(Integer id);
}
