package com.example.gestion_medica.repositories;

import com.example.gestion_medica.entites.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
