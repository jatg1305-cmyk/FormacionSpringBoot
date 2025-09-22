package com.muerte.lenta.service;

import com.muerte.lenta.dto.UserDTO;
import com.muerte.lenta.model.User;
import com.muerte.lenta.repository.UserRepository;
import java.time.LocalDate;
import java.time.Period;

public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    @Override
    public UserDTO getUserById(UserDTO user) {

        return user;
    }

    @Override
    public UserDTO getUsers(UserDTO user) {

        return user;
    }

    @Override
    public UserDTO insertUser(UserDTO user) {
        dataValidate(user);
        int edad = calculateage(user.getFechaNacimiento());
        User userDB = mapDataToDB(user,edad);
        userRepository.save(userDB);
        return user;
    }

    @Override
    public UserDTO updateUser(UserDTO user) {
        return user;
    }
    // validacion de datos que esta dentro de la clase user
    private UserDTO dataValidate(UserDTO user) {
        if (String.valueOf(user.getDocumento()).length() > 6 && String.valueOf(user.getDocumento()).length() <= 10) {
            if (user.getTipoDocumento().equals("CC") || user.getTipoDocumento().equals("TI") || user.getTipoDocumento().equals("RC") || user.getTipoDocumento().equals("CE")) {
                if (user.getPrimerNombre().matches("^[a-zA-Z]$") || user.getSegundoNombre().matches("^[a-zA-Z]$") || user.getPrimerApellido().matches("^¨[a-zA-Z]$") || user.getSegundoApellido().matches("^[a-zA-Z]$") || user.getRepresentanteLegal().matches("^[a-zA-Z]$") || user.getCiudadDeNacimiento().matches("^[a-zA-Z]$") ) {
                        if (String.valueOf(user.getTelefono()).length() == 10){
                            if(user.getSanguineo().equals("A")||user.getSanguineo().equals("B")||user.getSanguineo().equals("AB")||user.getSanguineo().equals("O")){
                                if (user.getRh() == 1 || user.getRh() == 2){
                                    switch (user.getRh()){
                                        case 1:
                                            String.valueOf(user.getRh()).replace("1","+");
                                            break;
                                        default:
                                            String.valueOf(user.getRh()).replace("2","-");
                                    }
                                    return  user;
                                } else {
                                    System.out.println("mal RH");
                                }
                            }else {
                                System.out.println("mal el grupo sanguineo");
                            }
                        }else {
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

    private int calculateage(LocalDate fechaNacimiento){
        return Period.between(fechaNacimiento,LocalDate.now()).getYears();
    }

    private User mapDataToDB(UserDTO user, int edad) {
        User userDB = new User();
        userDB.setDocumento(user.getDocumento());
        userDB.setTipoDocumento(user.getTipoDocumento());
        userDB.setPrimerNombre(user.getPrimerNombre());
        userDB.setSegundoNombre(user.getSegundoNombre());
        userDB.setPrimerApellido(user.getPrimerApellido());
        userDB.setSegundoApellido(user.getSegundoApellido());
        userDB.setFechaNacimiento(user.getFechaNacimiento().toString());
        userDB.setEdad(edad);
        userDB.setDireccion(user.getDireccion());
        userDB.setSanguineo(user.getSanguineo());
        userDB.setRh(userDB.getRh());
        userDB.setRepresentanteLegal(user.getRepresentanteLegal());
        userDB.setTelefono(user.getTelefono());

        return userDB;
    }
    private UserDTO mapDataToDTO(User user,int edad){
        UserDTO userDTO = new User();
        user.setDocumento(user.getDocumento());
        user.setTipoDocumento((user.getTipoDocumento()));
        user.setPrimerNombre(user.getPrimerNombre());
        user.setSegundoNombre(user.getSegundoNombre());
        user.setPrimerApellido(user);
        user.setSegundoApellido(user.getSegundoApellido());


    }


    private UserDTO dataGet(UserDTO user) {
        return user;
    }

    private UserDTO dataUpdate(UserDTO user) {
        return user;
    }

}
