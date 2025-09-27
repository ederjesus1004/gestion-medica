package com.example.gestion_medica.Controllers;

import com.example.gestion_medica.entites.MedicoEspecialista;
import com.example.gestion_medica.services.MedicoEspecialistaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/medicoespecialistas")
public class MedicoEspecialistaController {

    @Autowired
    private MedicoEspecialistaService medicoEspecialistaService;

    @GetMapping
    public List<MedicoEspecialista> getAll() {
        return medicoEspecialistaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicoEspecialista> getById(@PathVariable Integer id) {
        Optional<MedicoEspecialista> medicoEspecialista = medicoEspecialistaService.findById(id);
        return medicoEspecialista.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public MedicoEspecialista create(@RequestBody MedicoEspecialista medicoEspecialista) {
        return medicoEspecialistaService.save(medicoEspecialista);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicoEspecialista> update(@PathVariable Integer id, @RequestBody MedicoEspecialista medicoEspecialista) {
        if (!medicoEspecialistaService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        medicoEspecialista.setId(id);
        return ResponseEntity.ok(medicoEspecialistaService.save(medicoEspecialista));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!medicoEspecialistaService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        medicoEspecialistaService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
