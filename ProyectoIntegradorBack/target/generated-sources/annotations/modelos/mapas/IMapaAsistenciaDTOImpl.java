package modelos.mapas;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import modelos.Asistencia;
import modelos.dtos.AsistenciaDTO;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-27T16:34:05-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class IMapaAsistenciaDTOImpl implements IMapaAsistenciaDTO {

    @Override
    public AsistenciaDTO convertirADTO(Asistencia asistencia) {
        if ( asistencia == null ) {
            return null;
        }

        AsistenciaDTO asistenciaDTO = new AsistenciaDTO();

        asistenciaDTO.setFecha( asistencia.getFecha() );
        asistenciaDTO.setObservacion( asistencia.getObservacion() );
        asistenciaDTO.setEstado( asistencia.getEstado() );
        asistenciaDTO.setId( asistencia.getId() );

        return asistenciaDTO;
    }

    @Override
    public List<AsistenciaDTO> convertirListaDTO(List<Asistencia> lista) {
        if ( lista == null ) {
            return null;
        }

        List<AsistenciaDTO> list = new ArrayList<AsistenciaDTO>( lista.size() );
        for ( Asistencia asistencia : lista ) {
            list.add( convertirADTO( asistencia ) );
        }

        return list;
    }
}
