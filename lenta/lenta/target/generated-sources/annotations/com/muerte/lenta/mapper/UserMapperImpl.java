package com.muerte.lenta.mapper;

import com.muerte.lenta.dto.UserDTO;
import com.muerte.lenta.model.User;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-23T09:35:06-0500",
    comments = "version: 1.6.1, compiler: javac, environment: Java 21.0.8 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDTO mapToDto(User model) {
        if ( model == null ) {
            return null;
        }

        UserDTO userDTO = new UserDTO();

        userDTO.setDocumento( model.getDocumentNumber() );
        userDTO.setPrimerNombre( model.getPrimerNombre() );
        userDTO.setSegundoNombre( model.getSegundoNombre() );
        userDTO.setPrimerApellido( model.getPrimerApellido() );
        userDTO.setSegundoApellido( model.getSegundoApellido() );
        if ( model.getFechaNacimiento() != null ) {
            userDTO.setFechaNacimiento( LocalDate.parse( model.getFechaNacimiento() ) );
        }
        userDTO.setDireccion( model.getDireccion() );
        userDTO.setSanguineo( model.getSanguineo() );
        userDTO.setRh( model.getRh() );
        userDTO.setRepresentanteLegal( model.getRepresentanteLegal() );
        userDTO.setTelefono( model.getTelefono() );

        return userDTO;
    }

    @Override
    public User mapToModel(UserDTO dto) {
        if ( dto == null ) {
            return null;
        }

        User user = new User();

        user.setDocumentNumber( dto.getDocumento() );
        user.setPrimerNombre( dto.getPrimerNombre() );
        user.setSegundoNombre( dto.getSegundoNombre() );
        user.setPrimerApellido( dto.getPrimerApellido() );
        user.setSegundoApellido( dto.getSegundoApellido() );
        if ( dto.getFechaNacimiento() != null ) {
            user.setFechaNacimiento( DateTimeFormatter.ISO_LOCAL_DATE.format( dto.getFechaNacimiento() ) );
        }
        user.setDireccion( dto.getDireccion() );
        user.setSanguineo( dto.getSanguineo() );
        user.setRh( dto.getRh() );
        user.setRepresentanteLegal( dto.getRepresentanteLegal() );
        user.setTelefono( dto.getTelefono() );

        return user;
    }
}
