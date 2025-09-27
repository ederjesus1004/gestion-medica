package com.example.gestion_medica.services;

import com.example.gestion_medica.entites.MedicoEspecialista;
import java.util.List;
import java.util.Optional;

public interface MedicoEspecialistaService {
    List<MedicoEspecialista> findAll();
    Optional<MedicoEspecialista> findById(Integer id);
    MedicoEspecialista save(MedicoEspecialista medicoEspecialista);
    void deleteById(Integer id);
}
