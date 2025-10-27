package servicios;

import modelos.Asistencia;
import modelos.dtos.AsistenciaDTO;
import modelos.mapas.IMapaAsistenciaDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import repositorios.IAsistenciaRepositorio;

import java.util.List;
import java.util.Optional;

@Service
public class AsistenciaServicio {
    @Autowired
    IAsistenciaRepositorio repositorio;

    @Autowired
    IMapaAsistenciaDTO mapa;

    // Guardar una asistencia
    public AsistenciaDTO guardarAsistencia(Asistencia datosAsistencia) throws Exception {
        try {
            return this.mapa.convertirADTO(this.repositorio.save(datosAsistencia));
        } catch (Exception error) {
            throw new Exception("Error al guardar la asistencia: " + error.getMessage());
        }
    }

    // Buscar todas las asistencias
    public List<AsistenciaDTO> buscarAsistencias() throws Exception {
        try {
            return this.mapa.convertirListaDTO(this.repositorio.findAll());
        } catch (Exception error) {
            throw new Exception("Error al listar las asistencias: " + error.getMessage());
        }
    }

    //Buscar una asistencia por ID
    public AsistenciaDTO buscarAsistenciaPorId(Integer id) throws Exception {
        try {
            Optional<Asistencia> asistenciaBuscada = this.repositorio.findById(id);
            if (asistenciaBuscada.isPresent()) {
                return this.mapa.convertirADTO(asistenciaBuscada.get());
            } else {
                throw new Exception("Asistencia no encontrada");
            }
        } catch (Exception error) {
            throw new Exception(" Error al buscar la asistencia: " + error.getMessage());
        }
    }
}
