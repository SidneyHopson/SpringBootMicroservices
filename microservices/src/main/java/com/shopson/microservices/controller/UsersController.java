package com.shopson.microservices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopson.microservices.model.UserDto;
import com.shopson.microservices.service.UsersService;

import lombok.extern.log4j.Log4j2;

@RestController
@Log4j2 
@RequestMapping("/users")
public class UsersController {

    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

     @GetMapping("/all")
    public ResponseEntity<List<UserDto>> getAllUsers() {

        return ResponseEntity.ok(usersService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {

        return ResponseEntity.ok(usersService.getUserById(id));
    }
    
}
