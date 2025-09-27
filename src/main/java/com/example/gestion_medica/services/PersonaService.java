package com.example.gestion_medica.services;

import com.example.gestion_medica.entites.Persona;
import java.util.List;
import java.util.Optional;

public interface PersonaService {
    List<Persona> findAll();
    Optional<Persona> findById(Integer id);
    Persona save(Persona persona);
    void deleteById(Integer id);
}
