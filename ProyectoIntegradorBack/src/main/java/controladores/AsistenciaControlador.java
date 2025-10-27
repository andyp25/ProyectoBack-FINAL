package controladores;

import modelos.Asistencia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import servicios.AsistenciaServicio;

@RestController
@RequestMapping("/asistencias")
public class AsistenciaControlador {
    @Autowired
    private AsistenciaServicio servicio;

    //Guardar asistencia
    @PostMapping
    public ResponseEntity<?> activarServicioGuardar(@RequestBody Asistencia datosAsistencia) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.guardarAsistencia(datosAsistencia));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Buscar todas las asistencias
    @GetMapping
    public ResponseEntity<?> activarServicioBuscarTodos() {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarAsistencias());
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Buscar asistencia por ID
    @GetMapping("/{id}")
    public ResponseEntity<?> activarServicioBuscarAsistenciaID(@PathVariable Integer id) {
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.servicio.buscarAsistenciaPorId(id));
        } catch (Exception error) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
