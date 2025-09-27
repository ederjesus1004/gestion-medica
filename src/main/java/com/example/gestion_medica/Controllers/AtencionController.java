package com.example.gestion_medica.Controllers;

import com.example.gestion_medica.entites.Atencion;
import com.example.gestion_medica.services.AtencionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {

    @Autowired
    private AtencionService atencionService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Page<Atencion> getAll(@RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return atencionService.findAll(pageable);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    public ResponseEntity<Atencion> getById(@PathVariable Integer id) {
        Optional<Atencion> atencion = atencionService.findById(id);
        return atencion.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    public Atencion create(@RequestBody Atencion atencion) {
        return atencionService.save(atencion);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    public ResponseEntity<Atencion> update(@PathVariable Integer id, @RequestBody Atencion atencion) {
        if (!atencionService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        atencion.setId(id);
        return ResponseEntity.ok(atencionService.save(atencion));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (!atencionService.findById(id).isPresent()) {
            return ResponseEntity.notFound().build();
        }
        atencionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Endpoint para que el paciente autenticado vea solo sus atenciones
    @GetMapping("/mias")
    @PreAuthorize("hasRole('PACIENTE')")
    public List<Atencion> getAtencionesMias(Authentication authentication) {
        String username = authentication.getName();
        // Aquí deberías buscar el paciente por el username y luego sus atenciones
        // Suponiendo que el username es el mismo que el usuario de la entidad Paciente
        // Puedes ajustar esta lógica según tu modelo
        return atencionService.findByPacienteUsername(username);
    }

    @GetMapping("/fecha")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    public List<Atencion> getByFecha(@RequestParam Date fecha) {
        return atencionService.findByFecha(fecha);
    }

    @GetMapping("/medico/{empleadoId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    public List<Atencion> getByEmpleado(@PathVariable Integer empleadoId) {
        return atencionService.findByEmpleadoId(empleadoId);
    }

    @GetMapping("/paciente/{pacienteId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MEDICO')")
    public List<Atencion> getByPaciente(@PathVariable Integer pacienteId) {
        return atencionService.findByPacienteId(pacienteId);
    }
}
