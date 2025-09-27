package com.example.gestion_medica.repositories;

import com.example.gestion_medica.entites.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Date;
import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Integer> {
    List<Atencion> findByFecha(Date fecha);
    List<Atencion> findByEmpleadoId(Integer empleadoId);
    List<Atencion> findByPacienteId(Integer pacienteId);
    Page<Atencion> findAll(Pageable pageable);
}
