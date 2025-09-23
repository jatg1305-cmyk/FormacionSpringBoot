package com.muerte.lenta.service;

import com.muerte.lenta.dto.UserDTO;

import java.util.List;

public interface UserService{

    UserDTO getUserByDocument(String document);
    List<UserDTO> getAllUsers();
    UserDTO insertUser(UserDTO user);
    UserDTO updateUser(UserDTO user);
}
