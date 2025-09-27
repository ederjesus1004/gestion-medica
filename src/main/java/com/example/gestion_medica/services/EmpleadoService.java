package com.example.gestion_medica.services;

import com.example.gestion_medica.entites.Empleado;
import java.util.List;
import java.util.Optional;

public interface EmpleadoService {
    List<Empleado> findAll();
    Optional<Empleado> findById(Integer id);
    Empleado save(Empleado empleado);
    void deleteById(Integer id);
}
