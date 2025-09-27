package com.example.gestion_medica.repositories;

import com.example.gestion_medica.entites.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Integer> {
}
