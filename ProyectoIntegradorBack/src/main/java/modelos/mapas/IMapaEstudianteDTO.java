package modelos.mapas;

import modelos.Estudiante;
import modelos.dtos.EstudianteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import java.util.List;

@Mapper(componentModel = "spring")
public interface IMapaEstudianteDTO {

    IMapaEstudianteDTO INSTANCE = Mappers.getMapper(IMapaEstudianteDTO.class);

    //Convertir un modelo Estudiante a DTO
    @Mapping(source = "usuario.nombre", target = "nombre")
    @Mapping(source = "usuario.rol", target = "rol")
    @Mapping(source = "promedio", target = "promedio")
    @Mapping(source = "fechaNacimiento", target = "fechaNacimiento")
    EstudianteDTO convertirADTO(Estudiante estudiante);

    // Convertir una lista de Estudiante a una lista de DTO
    List<EstudianteDTO> convertirListaDTO(List<Estudiante> lista);
}
