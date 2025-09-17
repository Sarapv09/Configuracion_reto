package co.edu.udem.ejemplodockercompose.controller;

import co.edu.udem.ejemplodockercompose.model.Estudiante;
import co.edu.udem.ejemplodockercompose.repository.EstudianteRepository;
import co.edu.udem.ejemplodockercompose.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("api")
public class EstudianteController {
    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @GetMapping("/saludo")
    public String holaMundo(){
        return "Hola Mundo";
    }

    @GetMapping("/estudiantes")
    public List<Estudiante> getEstudiantes(){
        return estudianteService.findAll();
    }

    @PostMapping("/estudiantes")
    public Estudiante createEstudiante(@RequestBody Estudiante estudiante) {
        return estudianteService.create(estudiante);
    }

    @Autowired
    private EstudianteRepository estudianteRepository;


    @PutMapping("/estudiantes/{id}")
    public ResponseEntity<Estudiante> updateEstudiante(
            @PathVariable Long id,
            @RequestBody Estudiante estudianteActualizado) {

        return estudianteRepository.findById(id)
                .map(est -> {
                    est.setNombres(estudianteActualizado.getNombres());
                    est.setApellidos(estudianteActualizado.getApellidos());
                    est.setEmail(estudianteActualizado.getEmail());
                    return ResponseEntity.ok(estudianteRepository.save(est));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

}
