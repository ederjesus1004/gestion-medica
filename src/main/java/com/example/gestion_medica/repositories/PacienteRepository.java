package com.example.gestion_medica.repositories;

import com.example.gestion_medica.entites.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Integer> {
}
