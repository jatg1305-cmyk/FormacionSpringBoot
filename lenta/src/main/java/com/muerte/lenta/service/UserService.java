package com.muerte.lenta.service;

import com.muerte.lenta.dto.UserDTO;

public interface UserService{

    UserDTO getUserById(UserDTO user);
    UserDTO getUsers(UserDTO user);
    UserDTO insertUser(UserDTO user);
    UserDTO updateUser(UserDTO user);
}
