package modelos.mapas;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import modelos.Usuario;
import modelos.dtos.UsuarioGenericoDTO;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-27T16:34:05-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.8 (Microsoft)"
)
@Component
public class IMapaUsuarioDTOImpl implements IMapaUsuarioDTO {

    @Override
    public UsuarioGenericoDTO convertirADTO(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }

        UsuarioGenericoDTO usuarioGenericoDTO = new UsuarioGenericoDTO();

        usuarioGenericoDTO.setNombre( usuario.getNombre() );
        usuarioGenericoDTO.setCorreo( usuario.getCorreo() );
        usuarioGenericoDTO.setRol( usuario.getRol() );

        return usuarioGenericoDTO;
    }

    @Override
    public List<UsuarioGenericoDTO> convertirListaDTO(List<Usuario> lista) {
        if ( lista == null ) {
            return null;
        }

        List<UsuarioGenericoDTO> list = new ArrayList<UsuarioGenericoDTO>( lista.size() );
        for ( Usuario usuario : lista ) {
            list.add( convertirADTO( usuario ) );
        }

        return list;
    }
}
