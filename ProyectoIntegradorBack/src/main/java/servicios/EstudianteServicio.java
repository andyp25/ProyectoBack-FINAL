package servicios;

import modelos.Estudiante;
import modelos.dtos.EstudianteDTO;
import modelos.mapas.IMapaEstudianteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositorios.IEstudianteRepositorio;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteServicio {

    @Autowired
    private IEstudianteRepositorio repositorio;

    @Autowired
    private IMapaEstudianteDTO mapa;

    // Guardar un estudiante
    public EstudianteDTO guardarEstudiante(Estudiante datosEstudiante) throws Exception {
        try {
            Estudiante estudianteGuardado = repositorio.save(datosEstudiante);
            return mapa.convertirADTO(estudianteGuardado);
        } catch (Exception error) {
            throw new Exception("Error al guardar el estudiante: " + error.getMessage());
        }
    }

    // Obtener todos los estudiantes
    public List<EstudianteDTO> buscarEstudiantes() throws Exception {
        try {
            List<Estudiante> listaEstudiantes = (List<Estudiante>) repositorio.findAll();
            return mapa.convertirListaDTO(listaEstudiantes);
        } catch (Exception error) {
            throw new Exception("Error al buscar los estudiantes: " + error.getMessage());
        }
    }

    //Buscar estudiante por ID
    public EstudianteDTO buscarEstudiantePorId(Integer id) throws Exception {
        try {
            Optional<Estudiante> estudianteBuscado = repositorio.findById(id);
            if (estudianteBuscado.isPresent()) {
                return mapa.convertirADTO(estudianteBuscado.get());
            } else {
                throw new Exception("Estudiante no encontrado");
            }
        } catch (Exception error) {
            throw new Exception("Error al buscar el estudiante: " + error.getMessage());
        }
    }
}
