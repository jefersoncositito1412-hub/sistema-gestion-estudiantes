
package com.universidad.estudiantes;

import com.universidad.estudiantes.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
@CrossOrigin(origins = {
    "http://localhost:5500",
    "http://127.0.0.1:5500"
})
public class EstudianteController {

    @Autowired
    private EstudianteRepository repository;

    // 1. Listar todos los estudiantes
    @GetMapping
    public List<Estudiante> listar() {
        return repository.findAll();
    }

    // 2. Registrar un estudiante
    @PostMapping
    public ResponseEntity<Estudiante> guardar(
            @RequestBody Estudiante estudiante) {

        Estudiante nuevo = repository.save(estudiante);

        return ResponseEntity.status(201).body(nuevo);
    }

    // 3. Buscar estudiante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> buscar(
            @PathVariable Long id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Actualizar estudiante
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(
            @PathVariable Long id,
            @RequestBody Estudiante estudiante) {

        return repository.findById(id)
                .map(existente -> {

                    existente.setNombres(estudiante.getNombres());
                    existente.setApellidos(estudiante.getApellidos());
                    existente.setDni(estudiante.getDni());
                    existente.setCorreo(estudiante.getCorreo());
                    existente.setCarrera(estudiante.getCarrera());

                    Estudiante actualizado = repository.save(existente);

                    return ResponseEntity.ok(actualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Eliminar estudiante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
