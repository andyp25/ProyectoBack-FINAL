package modelos.mapas;

import modelos.Asistencia;
import modelos.dtos.AsistenciaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaAsistenciaDTO {
    @Mapping(source = "fecha", target = "fecha")
    @Mapping(source = "observacion", target = "observacion")
    @Mapping(source = "estado", target = "estado")
    AsistenciaDTO convertirADTO(Asistencia asistencia);

    List<AsistenciaDTO> convertirListaDTO(List<Asistencia> lista);
}
