package com.muerte.lenta.service;

import com.muerte.lenta.dto.UserDTO;
import com.muerte.lenta.mapper.UserMapper;
import com.muerte.lenta.model.User;
import com.muerte.lenta.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDTO getUserByDocument(String document) {
        User byDocumentNumber = userRepository.findByDocumentNumber(document);
        UserDTO userDTO = userMapper.mapToDto(byDocumentNumber);
        return userDTO;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        List<User> allusers = userRepository.findAll();
        List<UserDTO> usersDOTs = allusers.stream()
                .map(userMapper::mapToDto).collect(Collectors.toList());
        return usersDOTs;
    }

    @Override
    public UserDTO insertUser(UserDTO user) {
        dataValidate(user);
        int edad = calculateage(user.getFechaNacimiento());
        User userDB = userMapper.mapToModel(user);
        userRepository.save(userDB);
        return user;
    }

    @Override
    public UserDTO updateUser(UserDTO userDTO) {
            User existingUser = userRepository.findByDocumentNumber(userDTO.getDocumento());
            existingUser.setPrimerNombre(userDTO.getPrimerNombre());
            existingUser.setSegundoNombre(userDTO.getSegundoNombre());
            existingUser.setPrimerApellido(userDTO.getPrimerApellido());
            existingUser.setSegundoApellido(userDTO.getSegundoApellido());
            existingUser.setTelefono(userDTO.getTelefono());
            existingUser.setRh(userDTO.getRh());
            existingUser.setSanguineo(userDTO.getSanguineo());
            existingUser.setDireccion(userDTO.getSanguineo());
            existingUser.setRepresentanteLegal(userDTO.getSanguineo());

            User updatedUser = userRepository.save(existingUser);
        return userMapper.mapToDto(updatedUser);
    }

    // validacion de datos que esta dentro de la clase user
    private UserDTO dataValidate(UserDTO user) {
        if (String.valueOf(user.getDocumento()).length() > 6 && String.valueOf(user.getDocumento()).length() <= 10) {
            if (user.getTipoDocumento().equals("CC") || user.getTipoDocumento().equals("TI") || user.getTipoDocumento().equals("RC") || user.getTipoDocumento().equals("CE")) {
                if (user.getPrimerNombre().matches("^[a-zA-Z]$") || user.getSegundoNombre().matches("^[a-zA-Z]$") || user.getPrimerApellido().matches("^¨[a-zA-Z]$") || user.getSegundoApellido().matches("^[a-zA-Z]$") || user.getRepresentanteLegal().matches("^[a-zA-Z]$") || user.getCiudadDeNacimiento().matches("^[a-zA-Z]$")) {
                    if (String.valueOf(user.getTelefono()).length() == 10) {
                        if (user.getSanguineo().equals("A") || user.getSanguineo().equals("B") || user.getSanguineo().equals("AB") || user.getSanguineo().equals("O")) {
                            if (user.getRh() == '+' || user.getRh() == '-') {
                                return user;
                            } else {
                                System.out.println("mal RH");
                            }
                        } else {
                            System.out.println("mal el grupo sanguineo");
                        }
                    } else {
                        System.out.println("mal el telefono");
                    }

                } else {
                    System.out.println("mal el nombre"); //puede ser cualquiera
                }
            } else {
                System.out.println("mal el tipo de docuemnto");
            }

        } else {
            System.out.println("mal el tipo de docuemnto");
        }

        return null;
    }

    private int calculateage(LocalDate fechaNacimiento) {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }





 //   private UserDTO dataGet(UserDTO user) {
   //     return user;
   // }

    //private UserDTO dataUpdate(UserDTO user) {
     //   return user;
    //}

}
