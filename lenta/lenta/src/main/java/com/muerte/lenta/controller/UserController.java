package com.muerte.lenta.controller;

import com.muerte.lenta.dto.UserDTO;
import com.muerte.lenta.service.UserService;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController // lo qeu hay despues de esto se hace automaticamente a formato JSON
@RequestMapping("/user")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<UserDTO> findByDocument(@RequestParam("document") String document) {
        return new ResponseEntity<>( userService.getUserByDocument(document), HttpStatus.OK);
    }
}
