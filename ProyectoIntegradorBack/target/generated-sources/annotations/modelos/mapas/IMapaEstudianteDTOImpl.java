package modelos.mapas;

import ayudas.Roles;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import modelos.Estudiante;
import modelos.Usuario;
import modelos.dtos.EstudianteDTO;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-27T16:34:05-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class IMapaEstudianteDTOImpl implements IMapaEstudianteDTO {

    @Override
    public EstudianteDTO convertirADTO(Estudiante estudiante) {
        if ( estudiante == null ) {
            return null;
        }

        EstudianteDTO estudianteDTO = new EstudianteDTO();

        estudianteDTO.setNombre( estudianteUsuarioNombre( estudiante ) );
        estudianteDTO.setRol( estudianteUsuarioRol( estudiante ) );
        estudianteDTO.setPromedio( estudiante.getPromedio() );
        estudianteDTO.setFechaNacimiento( estudiante.getFechaNacimiento() );

        return estudianteDTO;
    }

    @Override
    public List<EstudianteDTO> convertirListaDTO(List<Estudiante> lista) {
        if ( lista == null ) {
            return null;
        }

        List<EstudianteDTO> list = new ArrayList<EstudianteDTO>( lista.size() );
        for ( Estudiante estudiante : lista ) {
            list.add( convertirADTO( estudiante ) );
        }

        return list;
    }

    private String estudianteUsuarioNombre(Estudiante estudiante) {
        if ( estudiante == null ) {
            return null;
        }
        Usuario usuario = estudiante.getUsuario();
        if ( usuario == null ) {
            return null;
        }
        String nombre = usuario.getNombre();
        if ( nombre == null ) {
            return null;
        }
        return nombre;
    }

    private Roles estudianteUsuarioRol(Estudiante estudiante) {
        if ( estudiante == null ) {
            return null;
        }
        Usuario usuario = estudiante.getUsuario();
        if ( usuario == null ) {
            return null;
        }
        Roles rol = usuario.getRol();
        if ( rol == null ) {
            return null;
        }
        return rol;
    }
}
