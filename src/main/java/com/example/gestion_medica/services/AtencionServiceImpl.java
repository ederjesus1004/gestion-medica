package com.example.gestion_medica.services;

import com.example.gestion_medica.entites.Atencion;
import com.example.gestion_medica.repositories.AtencionRepository;
import com.example.gestion_medica.repositories.PacienteRepository;
import com.example.gestion_medica.entites.Paciente;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AtencionServiceImpl implements AtencionService {
    @Autowired
    private AtencionRepository atencionRepository;
    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public List<Atencion> findAll() {
        return atencionRepository.findAll();
    }

    @Override
    public Page<Atencion> findAll(Pageable pageable) {
        return atencionRepository.findAll(pageable);
    }

    @Override
    public Optional<Atencion> findById(Integer id) {
        return atencionRepository.findById(id);
    }

    @Override
    public Atencion save(Atencion atencion) {
        return atencionRepository.save(atencion);
    }

    @Override
    public void deleteById(Integer id) {
        atencionRepository.deleteById(id);
    }

    @Override
    public List<Atencion> findByFecha(Date fecha) {
        return atencionRepository.findByFecha(fecha);
    }

    @Override
    public List<Atencion> findByEmpleadoId(Integer empleadoId) {
        return atencionRepository.findByEmpleadoId(empleadoId);
    }

    @Override
    public List<Atencion> findByPacienteId(Integer pacienteId) {
        return atencionRepository.findByPacienteId(pacienteId);
    }

    @Override
    public List<Atencion> findByPacienteUsername(String username) {
        Paciente paciente = pacienteRepository.findAll().stream()
            .filter(p -> p.getPersona() != null && p.getPersona().getEmail().equals(username))
            .findFirst().orElse(null);
        if (paciente == null) return List.of();
        return atencionRepository.findByPacienteId(paciente.getId());
    }
}
