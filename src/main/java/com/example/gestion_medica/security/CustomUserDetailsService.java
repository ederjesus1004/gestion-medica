package com.example.gestion_medica.security;

import com.example.gestion_medica.entites.Usuario;
import com.example.gestion_medica.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findAll().stream()
                .filter(u -> u.getUsuario().equals(username))
                .findFirst()
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        String rol = "ROLE_" + (usuario.getPersona() != null ? usuario.getPersona().getEstado() ? "ADMIN" : "PACIENTE" : "PACIENTE");
        // Puedes ajustar la lógica de rol según tu modelo
        GrantedAuthority authority = new SimpleGrantedAuthority(rol);
        return new org.springframework.security.core.userdetails.User(usuario.getUsuario(), usuario.getContrasena(), Collections.singletonList(authority));
    }
}
