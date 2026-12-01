
package com.universidad.estudiantes;

import com.universidad.estudiantes.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class InicioController {

    @Autowired
    private EstudianteRepository repository;

    @GetMapping("/")
    public String inicio() {
        return "index";
    }

    @GetMapping("/registro")
    public String registro() {
        return "registro";
    }

    @GetMapping("/estudiantes")
    public String listarEstudiantes(Model model) {
        model.addAttribute("estudiantes", repository.findAll());
        return "estudiantes";
    }

    // Mostrar formulario de edición
    @GetMapping("/estudiantes/editar/{id}")
    public String editarEstudiante(@PathVariable Long id, Model model) {

        Estudiante estudiante = repository.findById(id).orElse(null);

        if (estudiante == null) {
            return "redirect:/estudiantes";
        }

        model.addAttribute("estudiante", estudiante);

        return "editar";
    }

    // Guardar cambios del estudiante
    @PostMapping("/estudiantes/actualizar")
    public String actualizarEstudiante(@ModelAttribute Estudiante estudiante) {

        repository.save(estudiante);

        return "redirect:/estudiantes";
    }

    // Eliminar estudiante
    @GetMapping("/estudiantes/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Long id) {

        repository.deleteById(id);

        return "redirect:/estudiantes";
    }

}
