package com.example.gestion_medica.repositories;

import com.example.gestion_medica.entites.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
}
