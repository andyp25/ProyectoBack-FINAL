package controladores;

import modelos.Estudiante;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import servicios.EstudianteServicio;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteControlador {
    @Autowired
    private EstudianteServicio servicio;

    // Guardar un estudiante
    @PostMapping
    public ResponseEntity<?> activarServicioGuardar(@RequestBody Estudiante datosEstudiante) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.guardarEstudiante(datosEstudiante));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Buscar todos los estudiantes
    @GetMapping
    public ResponseEntity<?> activarServicioBuscarTodos() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarEstudiantes());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Buscar estudiante por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> activarServicioBuscarEstudianteID(@PathVariable Integer id) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarEstudiantePorId(id));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
