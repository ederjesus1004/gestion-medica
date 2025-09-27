package com.example.gestion_medica.services;

import com.example.gestion_medica.entites.Atencion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface AtencionService {
    List<Atencion> findAll();
    Page<Atencion> findAll(Pageable pageable);
    Optional<Atencion> findById(Integer id);
    Atencion save(Atencion atencion);
    void deleteById(Integer id);
    List<Atencion> findByFecha(Date fecha);
    List<Atencion> findByEmpleadoId(Integer empleadoId);
    List<Atencion> findByPacienteId(Integer pacienteId);
    List<Atencion> findByPacienteUsername(String username);
}
