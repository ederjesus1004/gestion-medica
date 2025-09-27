package com.example.gestion_medica.services;

import com.example.gestion_medica.entites.MedicoEspecialista;
import com.example.gestion_medica.repositories.MedicoEspecialistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoEspecialistaServiceImpl implements MedicoEspecialistaService {
    @Autowired
    private MedicoEspecialistaRepository medicoEspecialistaRepository;

    @Override
    public List<MedicoEspecialista> findAll() {
        return medicoEspecialistaRepository.findAll();
    }

    @Override
    public Optional<MedicoEspecialista> findById(Integer id) {
        return medicoEspecialistaRepository.findById(id);
    }

    @Override
    public MedicoEspecialista save(MedicoEspecialista medicoEspecialista) {
        return medicoEspecialistaRepository.save(medicoEspecialista);
    }

    @Override
    public void deleteById(Integer id) {
        medicoEspecialistaRepository.deleteById(id);
    }
}
