package com.example.gestion_medica.Controllers;

import com.example.gestion_medica.entites.Especialidad;
import com.example.gestion_medica.services.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/especialidades")
public class EspecialidadController {

    @Autowired
    private EspecialidadService especialidadService;

    @GetMapping
    public List<Especialidad> getAll() {
        return especialidadService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Especialidad> getById(@PathVariable Integer id) {
        Optional<Especialidad> especialidad = especialidadService.findById(id);
        return especialidad.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Especialidad create(@RequestBody Especialidad especialidad) {
        return especialidadService.save(especialidad);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Especialidad> update(@PathVariable Integer id, @RequestBody Especialidad especialidad) {
        if (!especialidadService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        especialidad.setId(id);
        return ResponseEntity.ok(especialidadService.save(especialidad));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!especialidadService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        especialidadService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
